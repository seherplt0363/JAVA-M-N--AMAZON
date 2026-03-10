package com.ecommerce.model;

public class ElektronicProduct extends  Product{

    public ElektronicProduct(int id,String name,double price,int stock){
        super(id,name,price,stock);
    }

    @Override
    public String getcategory() {
        return "ELEKRONİC";
    }
}
