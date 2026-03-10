package com.ecommerce.payment;

public class CredidCartPayment implements  Payment {

    private String cardNumber;

    public CredidCartPayment(String cardNumber){
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount){

        System.out.println("Credit Card ile ödeme yapıldı.");
        System.out.println("Kart No: " + cardNumber);
        System.out.println("Ödenen Tutar: " + amount + " TL");

    }

}