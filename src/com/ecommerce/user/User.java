package com.ecommerce.user;

import com.ecommerce.cart.Cart;

public class User {

    private int id;
    private String name;
    private Cart cart;

    public User(int id, String name){
        this.id = id;
        this.name = name;
        this.cart = new Cart();
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public Cart getCart(){
        return cart;
    }
}
