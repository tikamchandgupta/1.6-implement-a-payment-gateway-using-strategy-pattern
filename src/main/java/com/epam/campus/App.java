package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        PaymentService paymentService = new PaymentService();
        CreditCardPayment creditCardPayment = new CreditCardPayment();
        BitcoinPayment bitcoinPayment = new BitcoinPayment();
        paymentService.createPayment(creditCardPayment);
        paymentService.createPayment(bitcoinPayment);
    }
}
