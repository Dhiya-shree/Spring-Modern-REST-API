package com.mvc.todo.service.user;

import com.mvc.todo.request.PasswordUpdateRequest;
import com.mvc.todo.response.UserResponse;

public interface UserService {
    UserResponse getUserInfo();
    void deleteUser();
    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);
}
