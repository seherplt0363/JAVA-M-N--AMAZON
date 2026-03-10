package com.ecommerce.payment;

public class CashPayment implements Payment {

    @Override
    public void pay(double amount){

        System.out.println("Kapıda ödeme seçildi.");
        System.out.println("Ödenecek Tutar: " + amount + " TL");

    }

}