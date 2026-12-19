package com.learning.patterns.creational.Builder;

public class UserBuilder {
    String name;
    String email;
    int age;
    String address;
    String phoneNumber;

    public UserBuilder(String name,String email){
        this.name=name;
        this.email=email;
    }

    public UserBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    public UserBuilder setAddress(String address) {
        this.address = address;
        return this;
    }

    public UserBuilder setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public User build(){
        return new User(this);
    }
}
