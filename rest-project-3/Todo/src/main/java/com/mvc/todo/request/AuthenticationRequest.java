package com.mvc.todo.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthenticationRequest {

    @NotBlank(message = "Mail is mandatory")
    @Email(message="Invalid mail format")
    private String mail;

    @NotBlank(message = "Password is mandatory")
    @Size(min=3,max = 20,message = "Password must be at least 3 characters")
    private String password;

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
