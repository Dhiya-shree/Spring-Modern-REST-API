package com.mvc.todo.controller;

import com.mvc.todo.request.AuthenticationRequest;
import com.mvc.todo.request.RegisterRequest;
import com.mvc.todo.response.AuthenticationResponse;
import com.mvc.todo.service.auth.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name="Authentication REST endpoints")
public class AuthenticationController {

    private  final AuthenticationService service;


    public AuthenticationController(AuthenticationService service) {
        this.service = service;
    }

    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Register user ")
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest registerRequest) throws Exception {
        service.register(registerRequest);
    }

    @Operation(summary = "Login and share user auth token")
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public AuthenticationResponse login(@Valid @RequestBody AuthenticationRequest authenticationRequest){
        return service.login(authenticationRequest);
    }
}
