package com.ecommerce.discount;
import java.time.LocalDate;
public class PercentageDiscount implements Discount{


        private String code;
        private double percentage;
        private double minCartAmount;
        private LocalDate expiryDate;

        public PercentageDiscount(String code, double percentage, double minCartAmount, LocalDate expiryDate){
            this.code = code;
            this.percentage = percentage;
            this.minCartAmount = minCartAmount;
            this.expiryDate = expiryDate;
        }

        @Override
        public double apply(double totalPrice){
            if(!isValid(totalPrice, LocalDate.now())){
                return totalPrice;
            }
            return totalPrice - (totalPrice * percentage / 100);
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


