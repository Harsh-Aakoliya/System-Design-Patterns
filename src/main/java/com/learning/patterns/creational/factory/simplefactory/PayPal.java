package com.learning.patterns.creational.factory.simplefactory;

public class PayPal implements Payment {
    @Override
    public void pay() {
        System.out.println("Paying using PayPal");
    }
}
