package com.ecommerce.discount;

import java.time.LocalDate;

public interface Discount {



    // Sepete uygulanacak indirimli fiyatı döndürür
    double apply(double totalPrice);

    // kuppon geçerli mi
    boolean isValid(double totalPrice, LocalDate date);

    // Kupon kodu
    String getCode();
}
