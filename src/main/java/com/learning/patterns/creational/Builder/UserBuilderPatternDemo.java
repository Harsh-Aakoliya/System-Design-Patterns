package com.learning.patterns.creational.Builder;

public class UserBuilderPatternDemo {
    static void main() {
        System.out.println("User builder design pattern demo");
        User user=new UserBuilder("Harsh","harsh@gmail.com")//this is mandatory parameter
                .setAddress("Delhi")
                .setAge(24)
                .setPhoneNumber("987654321")
                .build();
    }
}
