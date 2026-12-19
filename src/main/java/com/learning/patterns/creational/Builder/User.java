package com.learning.patterns.creational.Builder;

public class User {
    String name;
    String email;
    int age;
    String address;
    String phoneNumber;
    public User(UserBuilder user){
        this.name=user.name;
        this.email=user.email;
        this.age=user.age;
        this.address=user.address;
        this.phoneNumber=user.phoneNumber;
    }
}
