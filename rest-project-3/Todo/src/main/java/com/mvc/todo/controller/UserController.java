package com.mvc.todo.controller;

import com.mvc.todo.request.PasswordUpdateRequest;
import com.mvc.todo.response.UserResponse;
import com.mvc.todo.service.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @ResponseStatus(HttpStatus.OK)
    @Operation(summary="Get user details ")
    @GetMapping("/detail")
    public UserResponse getUserInfo(){
        return service.getUserInfo();
    }

    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Delete logged in user's account ")
    @DeleteMapping("/delete")
    public void deleteUser(){
        service.deleteUser();
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/password")
    @Operation(summary="Update user password")
    public void passwordUpdate(@Valid @RequestBody PasswordUpdateRequest passwordUpdateRequest){
        service.updatePassword(passwordUpdateRequest);
    }
}
