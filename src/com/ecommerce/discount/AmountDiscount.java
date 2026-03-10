package com.ecommerce.discount;

import java.time.LocalDate;

public class AmountDiscount implements Discount {

    private String code;
    private double amount;
    private double minCartAmount;
    private LocalDate expiryDate;

    public AmountDiscount(String code, double amount, double minCartAmount, LocalDate expiryDate){
        this.code = code;
        this.amount = amount;
        this.minCartAmount = minCartAmount;
        this.expiryDate = expiryDate;
    }

    @Override
    public double apply(double totalPrice){
        if(!isValid(totalPrice, LocalDate.now())){
            return totalPrice;
        }
        double discounted = totalPrice - amount;
        return discounted < 0 ? 0 : discounted;
    }

    @Override
    public boolean isValid(double totalPrice, LocalDate date){
        return date.isBefore(expiryDate) && totalPrice >= minCartAmount;
    }

    @Override
    public String getCode(){
        return code;
    }
}