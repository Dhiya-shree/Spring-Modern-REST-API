package com.mvc.todo.service.admin;

import com.mvc.todo.entity.Authority;
import com.mvc.todo.entity.User;
import com.mvc.todo.repository.UserRepository;
import com.mvc.todo.response.UserResponse;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    private final UserRepository userRepository;

    public AdminServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(user->new UserResponse(user)).toList();
    }

    @Override
    @Transactional
    public UserResponse promoteToAdmin(long id) {
        User user=userRepository.findById(id).orElse(null);
        if(user==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found for :"+id);
        }
        if(user.getAuthorityList().contains(ROLE_ADMIN)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST," User already admin ");
        }

        user.getAuthorityList().add(new Authority(ROLE_ADMIN));
        User saved=userRepository.save(user);
        return new UserResponse(saved);
    }

    @Override
    public void deleteNonAdminUser(long id) {
        User user=userRepository.findById(id).orElse(null);
        if(user==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found for :"+id);
        }
        if(user.getAuthorityList().contains(ROLE_ADMIN)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST," User is admin , can not delete");
        }

        userRepository.delete(user);

    }
}
