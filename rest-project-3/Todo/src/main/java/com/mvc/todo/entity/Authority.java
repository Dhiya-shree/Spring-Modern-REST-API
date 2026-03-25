package com.mvc.todo.entity;

import jakarta.persistence.Embeddable;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

// Embeddable - voilates 3 NF

@Embeddable
public class Authority implements GrantedAuthority {
    private String authority;

    public Authority(){}

    public Authority(String auth){
        authority=auth;
    }
    @Override
    public String getAuthority() {
        return authority;
    }
}
