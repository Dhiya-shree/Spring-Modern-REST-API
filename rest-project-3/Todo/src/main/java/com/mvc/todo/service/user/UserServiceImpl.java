package com.mvc.todo.service.user;

import com.mvc.todo.entity.User;
import com.mvc.todo.repository.UserRepository;
import com.mvc.todo.request.PasswordUpdateRequest;
import com.mvc.todo.response.UserResponse;
import com.mvc.todo.util.AuthenticatedUser;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserServiceImpl implements  UserService{
    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    private final UserRepository userRepository;
    private final AuthenticatedUser authenticatedUser;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, AuthenticatedUser authenticatedUser, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authenticatedUser = authenticatedUser;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @Transactional
    public UserResponse getUserInfo() {
        User user=authenticatedUser.getAuthenticatedUser();
        return new UserResponse(user);
    }

    @Override
    public void deleteUser() {
        User user=authenticatedUser.getAuthenticatedUser();
        if(isLastAdmin(user)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Last admin can not be deleted");
        }
        userRepository.delete(user);

    }

    private boolean isLastAdmin(User user) {

        boolean isAdmin=user.getAuthorityList().stream()
                .anyMatch(auth->
                        ROLE_ADMIN.equalsIgnoreCase(auth.getAuthority()));
        if(isAdmin){
            long count=userRepository.countAdminUsers();
            return count<=1;
        }
        return false;
    }

    @Override
    @Transactional
    public void updatePassword(PasswordUpdateRequest passwordUpdateRequest) {
        User user=authenticatedUser.getAuthenticatedUser();

        if(!user.getPassword().equals(passwordUpdateRequest.getOldPassword())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Current password is NOT correct");
        }

        if(!passwordUpdateRequest.getNewPassword().equals(passwordUpdateRequest.getNewPassword2())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"New passwords do NOT match");
        }

        if(user.getPassword().equals(passwordUpdateRequest.getNewPassword())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Current password and new password should not be same");
        }

        user.setPassword(passwordEncoder.encode(passwordUpdateRequest.getNewPassword()));

        userRepository.save(user);


    }
}
