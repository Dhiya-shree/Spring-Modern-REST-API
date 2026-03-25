package com.mvc.todo.service.auth;

import com.mvc.todo.entity.Authority;
import com.mvc.todo.entity.User;
import com.mvc.todo.repository.UserRepository;
import com.mvc.todo.request.AuthenticationRequest;
import com.mvc.todo.request.RegisterRequest;
import com.mvc.todo.response.AuthenticationResponse;
import com.mvc.todo.service.jwt.JwtService;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AuthenticationServiceImpl implements AuthenticationService{
    private final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
    private  final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public void register(RegisterRequest request) throws Exception {
       User user=userRepository.findByMail(request.getMail()).orElse(null);
       if(user!=null) {
           throw new ResponseStatusException(HttpStatus.FORBIDDEN,"User already registered with mail-id");
       }
        User newUser = getNewUser(request);

        userRepository.save(newUser);

    }

    private @NonNull User getNewUser(RegisterRequest request) {
        User newUser=new User();
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setMail(request.getMail());
        newUser.setAuthorityList(initialAuthority());
        return newUser;
    }

    private List<Authority> initialAuthority() {
        boolean isFirstUser=userRepository.count()==0;
        List<Authority> authorities=new ArrayList<>();
        if(isFirstUser){
            authorities.add(new Authority("ROLE_ADMIN"));
        }
        authorities.add(new Authority("ROLE_EMPLOYEE"));
        return authorities;
    }

    @Override
    @Transactional
    public AuthenticationResponse login(AuthenticationRequest authenticationRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authenticationRequest.getMail(),authenticationRequest.getPassword())
        );
        User user=userRepository.findByMail(authenticationRequest.getMail()).orElseThrow(()-> new UsernameNotFoundException("User not found for :"+authenticationRequest.getMail()));

       String token=jwtService.generateToken(new HashMap<>(),user);

       return new AuthenticationResponse(token);
    }
}

