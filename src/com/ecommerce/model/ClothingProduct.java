package com.ecommerce.model;

public class ClothingProduct extends Product{

    public ClothingProduct(int id,String name,double price,int stock){
        super(id,name,price,stock);
    }

    @Override
    public String getcategory() {
        return "CLOTHING";
    }

}
