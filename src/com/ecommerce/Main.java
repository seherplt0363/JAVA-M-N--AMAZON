package com.ecommerce;

import com.ecommerce.model.*;
import com.ecommerce.cart.*;
import com.ecommerce.user.User;
import com.ecommerce.payment.*;
import com.ecommerce.order.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Product book = new BookProduct(1,"Java Kitabı",200,10);
        Product phone = new ElektronicProduct(2,"Telefon",5000,5);
        Product tshirt = new ClothingProduct(3,"Tshirt",300,20);

        List<Product> products = new ArrayList<>();

        products.add(book);
        products.add(phone);
        products.add(tshirt);

        User user = new User(1,"Seher");

        boolean running = true;

        while(running){

            System.out.println("\n==== E-Commerce System ====");
            System.out.println("1. Ürünleri Gör");
            System.out.println("2. Sepete Ürün Ekle");
            System.out.println("3. Sepeti Gör");
            System.out.println("4. Sipariş Ver");
            System.out.println("5. Çıkış");

            int choice = scanner.nextInt();

            switch(choice){

                case 1:

                    System.out.println("\n--- Ürünler ---");

                    for(Product p : products){

                        System.out.println(
                                p.getId() + " - " +
                                        p.getName() + " - " +
                                        p.getPrice() + " TL"
                        );

                    }

                    break;

                case 2:

                    System.out.println("Ürün ID gir:");

                    int productId = scanner.nextInt();

                    System.out.println("Adet:");

                    int quantity = scanner.nextInt();

                    for(Product p : products){

                        if(p.getId() == productId){

                            user.getCart().addProduct(p,quantity);

                            System.out.println("Sepete eklendi.");

                        }

                    }

                    break;

                case 3:

                    System.out.println("\n--- Sepet ---");

                    user.getCart().listItems();

                    break;

                case 4:

                    List<OrderItem> items = new ArrayList<>();

                    for(CartItem item : user.getCart().getItems()){

                        items.add(new OrderItem(
                                item.getProduct(),
                                item.getQuantity()
                        ));

                    }

                    Order order = new Order(
                            1001,
                            user,
                            items,
                            user.getCart().getTotalPrice()
                    );

                    System.out.println("Ödeme Yöntemi Seç:");
                    System.out.println("1- Credit Card");
                    System.out.println("2- Paypal");
                    System.out.println("3- Cash");

                    int paymentChoice = scanner.nextInt();

                    Payment payment;

                    if(paymentChoice == 1){

                        payment = new CredidCartPayment("1234-5678");

                    }
                    else if(paymentChoice == 2){

                        payment = new PayPalPayment("user@mail.com");

                    }
                    else{

                        payment = new CashPayment();

                    }

                    order.completeOrder(payment);

                    break;

                case 5:

                    running = false;

                    System.out.println("Program kapatıldı.");

                    break;

                default:

                    System.out.println("Geçersiz seçim");

            }

        }

    }

}