package com.example.loginsystem.api.dto;

public class RegisterVO {

    private String username;

    public RegisterVO() {
    }

    public RegisterVO(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
