package com.learning.patterns.creational.factory.simplefactory;

public class PaymentFactoryDemo {
    public static void main(String[] args) {
        System.out.println("Request got for payment processing");
        PaymentFactory paymentFactory = new PaymentFactory();
        Payment payment= null;
        try {
            payment = paymentFactory.getPaymentMethodInstance("GooglePay");
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        payment.pay();
    }
}
