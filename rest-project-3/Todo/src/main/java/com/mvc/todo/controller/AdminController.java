package com.mvc.todo.controller;

import com.mvc.todo.response.UserResponse;
import com.mvc.todo.service.admin.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name="Admin REST API endpoints",description = "Operations related to Admin")
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/users")
    @Operation(summary = "Get all users")
    public List<UserResponse> getAllUsers(){
        return adminService.getAllUsers();
    }

    @PutMapping("/users/{id}")
    @Operation(summary = " Promote user to Admin")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse promoteToAdmin(@PathVariable @Min(1) long id){
       return adminService.promoteToAdmin(id);
    }

    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Delete a Non-admin user")
    public void deleteUser(@PathVariable @Min(1) long id){
        adminService.deleteNonAdminUser(id);
    }
}
