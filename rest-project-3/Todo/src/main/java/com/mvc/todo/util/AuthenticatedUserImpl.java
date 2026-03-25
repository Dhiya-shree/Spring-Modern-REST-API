package com.mvc.todo.util;

import com.mvc.todo.entity.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticatedUserImpl implements  AuthenticatedUser{

    @Override
    public User getAuthenticatedUser() {
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        if(auth==null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")){
            throw new AccessDeniedException("Authentication required");
        }
        return (User) auth.getPrincipal();
    }
}
