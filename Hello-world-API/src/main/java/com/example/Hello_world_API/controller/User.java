package com.example.Hello_world_API.controller;

public class User {

    private String name;
    private String gender;

    public User(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }
}
