package com.mvc.todo.service.auth;

import com.mvc.todo.request.AuthenticationRequest;
import com.mvc.todo.request.RegisterRequest;
import com.mvc.todo.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest request) throws Exception;
    AuthenticationResponse login(AuthenticationRequest authenticationRequest);
}
