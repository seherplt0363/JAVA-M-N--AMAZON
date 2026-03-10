package com.ecommerce.cart;

import com.ecommerce.discount.Discount;
import com.ecommerce.model.Product;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<CartItem> items;//sepeteki ürünlerin listesi


    public Cart(){
        items = new ArrayList<>();

    }


    public List<CartItem> getItems(){
        return items;
    }
    public void addProduct(Product product, int quantity){
        for(CartItem item : items){
            if(item.getProduct().getId() == product.getId()){
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public void removeProduct(int productId){
        items.removeIf(item -> item.getProduct().getId() == productId);
    }


    public double getTotalPrice(){
        double total = 0;
        for(CartItem item : items){
            total += item.getTotalprice();
        }
        return total;
    }
    public void listItems(){
        if(items.isEmpty()){
            System.out.println("Sepet boş");
            return;
        }
        for(CartItem item : items){
            System.out.println(
                    item.getProduct().getName()
                            + " x" + item.getQuantity()
                            + " = " + item.getTotalprice() + " TL"
            );
        }
        System.out.println("Toplam: " + getTotalPrice() + " TL");
    }

    public void applyDiscount(Discount discount){
        double totalBefore = getTotalPrice();
        double totalAfter = discount.apply(totalBefore);

        System.out.println("Kupon: " + discount.getCode());
        System.out.println("Toplam: " + totalBefore + " TL");
        System.out.println("İndirimli Toplam: " + totalAfter + " TL");
    }
}
