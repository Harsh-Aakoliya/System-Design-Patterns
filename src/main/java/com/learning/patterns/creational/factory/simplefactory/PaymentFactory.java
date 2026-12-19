package com.learning.patterns.creational.factory.simplefactory;

public class PaymentFactory{
    Payment getPaymentMethodInstance(String type) throws Exception {
        switch (type.toLowerCase()){
            case "paytm":
                return new Paytm();
            case "googlepay":
                return new GooglePay();
            case "paypal":
                return new PayPal();
            default:
                throw new Exception(type + "Is not a valid payment method");
        }
    }
}
