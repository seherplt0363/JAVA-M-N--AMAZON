package com.ecommerce.model;



public class BookProduct extends  Product{


    public  BookProduct(int id,String name,double price,int stock){
        super(id,name,price,stock);
    }

    @Override
    public String getcategory() {
        return "BOOK";
    }
}
