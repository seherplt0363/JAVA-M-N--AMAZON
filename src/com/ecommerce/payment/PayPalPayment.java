package com.ecommerce.payment;

public class PayPalPayment implements  Payment {

    private String email;

    public PayPalPayment(String email){
        this.email = email;
    }

    @Override
    public void pay(double amount){

        System.out.println("Paypal ile ödeme yapıldı.");
        System.out.println("Hesap: " + email);
        System.out.println("Ödenen Tutar: " + amount + " TL");

    }

}