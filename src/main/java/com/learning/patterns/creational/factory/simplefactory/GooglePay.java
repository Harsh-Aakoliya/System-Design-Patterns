package com.learning.patterns.creational.factory.simplefactory;

public class GooglePay implements Payment{
    @Override
    public void pay() {
        System.out.println("Paying using Google Pay");
    }
}
