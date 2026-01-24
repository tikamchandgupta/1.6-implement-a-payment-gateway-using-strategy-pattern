package com.epam.campus;

public class PayPalPayment implements Payment{
    @Override
    public void pay(){
        System.out.println("Payment by PayPal");
    }
}
