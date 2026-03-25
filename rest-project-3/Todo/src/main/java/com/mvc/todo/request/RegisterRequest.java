package com.mvc.todo.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "First name is mandatory")
    @Size(min=3,max=20,message = "Must be at least 3 characters long")
    private String firstName;

    @Size(min=3,max=20,message = "Must be at least 3 characters long")
    @NotBlank(message = "Last name is mandatory")
    private String lastName;

    @Email(message = "Invalid mail format")
    @NotBlank(message = "Mail is mandatory")
    private String mail;

    @Size(min=3,max=20,message = "Must be at least 3 characters long")
    @NotBlank(message = "Password is mandatory")
    private String password;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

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
