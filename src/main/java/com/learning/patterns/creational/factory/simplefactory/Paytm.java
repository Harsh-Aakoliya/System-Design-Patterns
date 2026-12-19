package com.learning.patterns.creational.factory.simplefactory;

public class Paytm implements Payment {
    @Override
    public void pay() {
        System.out.println("Paying using Paytm");
    }
}
