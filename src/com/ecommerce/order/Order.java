package com.ecommerce.order;

import com.ecommerce.payment.Payment;
import com.ecommerce.user.User;

import java.time.LocalDate;
import java.util.List;

public class Order {

    private int orderId;
    private User user;
    private List<OrderItem> items;
    private double totalPrice;
    private LocalDate orderDate;

    public Order(int orderId, User user, List<OrderItem> items, double totalPrice){

        this.orderId = orderId;
        this.user = user;
        this.items = items;
        this.totalPrice = totalPrice;
        this.orderDate = LocalDate.now();

    }

    public void printOrder(){

        System.out.println("Sipariş ID: " + orderId);
        System.out.println("Kullanıcı: " + user.getName());
        System.out.println("Tarih: " + orderDate);

        System.out.println("Ürünler:");

        for(OrderItem item : items){

            System.out.println(
                    item.getProduct().getName()
                            + " x" + item.getQuantity()
                            + " = " + item.getTotalPrice() + " TL"
            );

        }

        System.out.println("Toplam: " + totalPrice + " TL");

    }

    public void completeOrder(Payment payment){

        payment.pay(totalPrice);

        System.out.println("Sipariş tamamlandı ✅");

    }

}