package com.example.loginsystem.api.dto;

public class UserVO {

    private String username;

    public UserVO() {
    }

    public UserVO(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
