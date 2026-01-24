package com.epam.campus;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(){
        System.out.println("Payment by Credit card");
    }
}
