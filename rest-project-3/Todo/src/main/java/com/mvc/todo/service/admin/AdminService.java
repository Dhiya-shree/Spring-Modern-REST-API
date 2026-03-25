package com.mvc.todo.service.admin;

import com.mvc.todo.entity.User;
import com.mvc.todo.response.UserResponse;

import java.util.List;

public interface AdminService {
    List<UserResponse> getAllUsers();
    UserResponse promoteToAdmin(long id);
    void deleteNonAdminUser(long id);

}
