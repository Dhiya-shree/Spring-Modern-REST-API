package com.mvc.todo.response;

import com.mvc.todo.entity.Authority;
import com.mvc.todo.entity.User;

import java.util.List;

public class UserResponse {

    private long id;
    private String fullName;
    private String mail;
    private List<Authority> authorityList;

    public UserResponse(long id, String fullName, String mail, List<Authority> authorityList) {
        this.id = id;
        this.fullName = fullName;
        this.mail = mail;
        this.authorityList = authorityList;
    }

    public UserResponse(User user) {
        id=user.getId();
        fullName= user.getFirstName()+" "+user.getLastName();
        mail= user.getMail();
        authorityList=user.getAuthorityList();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public List<Authority> getAuthorityList() {
        return authorityList;
    }

    public void setAuthorityList(List<Authority> authorityList) {
        this.authorityList = authorityList;
    }
}
