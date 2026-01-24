package com.epam.campus;

public class BitcoinPayment implements Payment {
    @Override
    public void pay(){
        System.out.println("Payment by Bitcoin");
    }
}
