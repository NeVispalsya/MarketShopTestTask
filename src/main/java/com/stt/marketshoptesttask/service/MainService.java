package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Order;
import com.stt.marketshoptesttask.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
@RequiredArgsConstructor
public class MainService {
    private final ProductService productService;
    private final OrderService orderService;
    private final OrderItemService orderItemService;
    Scanner scanner = new Scanner(System.in);
    boolean end = true;
    @Value("${myapp.security.admin-password}")
    private String adminPassword;

    public void startMarketShop(){
        while(end){
            menuSwitch();
        }
    }
    public void addProductToMarket(){
        System.out.println("Write the name you want to add to the market");
        String name = scanner.nextLine();
        System.out.println("Write th price you want to add to the product");
        double price = Double.parseDouble(scanner.nextLine());
        productService.createProduct(name,price);
    }
    public void createOrderItemToMarket(){
        System.out.println("Welcome to the store, tell me your name to place an order!");
        Order order = orderService.createdOrder(scanner.nextLine());
        System.out.println("Write the name of the product you want to add to your order");
        Product product = productService.getProductByName(scanner.nextLine());
        System.out.println("Excellent! Write the quantity of this product");
        int quantity = Integer.parseInt(scanner.nextLine());
        Long idOrderItem = orderItemService.createOrderItem(product,order,quantity);
        System.out.println("Excellent, the order has been successfully created! " +
                "Your number order for update order: "+idOrderItem);
    }
    public void updateOrderItemToMarket(){
        System.out.println("Great, do you want to update your order? Y/N");
        String ans = scanner.nextLine();
        if (ans.equals("Y")){
            System.out.println("Tell me your order number");
            Long id = Long.parseLong(scanner.nextLine());
            System.out.println("Write the name of the product you want to add to your order");
            Product product = productService.getProductByName(scanner.nextLine());
            scanner.nextLine();
            System.out.println("Please write how much quantity you would like to update your order for?");
            int quantity = Integer.parseInt(scanner.nextLine());
            orderItemService.updateOrderItem(id,quantity,product);
            System.out.println("Excellent, the order has been successfully updated!");
        }
    }
    public void showMostPopularProduct(){
        orderItemService.showPopularProducts();
    }
    public void showAllProduct(){
        productService.getAllProducts();
    }
    public void deletedProductById(){
        System.out.println("Please enter admin password");
        String pass = scanner.nextLine();
        if (pass.equals(adminPassword)){
            System.out.println("Great! Enter the product ID you want to delete?");
            Long id = Long.parseLong(scanner.nextLine());
            productService.deleteById(id);
        }
    }
    public void deletedAllProduct(){
        System.out.println("Please enter admin password");
        String pass = scanner.nextLine();
        if (pass.equals(adminPassword)){
            System.out.println("Great! You ready deleted all product?Y/N");
            String ans = scanner.nextLine();
            if(ans.equals("Y")){
                productService.deletedAllProducts();
            }
        }else{
            System.out.println("Wrong password");
        }
    }
    public void menuSwitch(){
        System.out.println("Choose what number action you want to do?");
        System.out.println("1 Add a new product to the market with admin pass");
        System.out.println("2 Add a product to your order");
        System.out.println("3 Add more products to your completed order");
        System.out.println("4 Show all product");
        System.out.println("5 View the most popular products");
        System.out.println("6 Deleted product with admin pass");
        System.out.println("7 Deleted all product witch admin pass");
        System.out.println("8 Exit");
        String ans = scanner.nextLine();
        methodFromMenu(ans);
    }
    public void methodFromMenu(String ans){
        switch (ans){
            case "1" -> addProductToMarket();
            case "2" -> createOrderItemToMarket();
            case "3" -> updateOrderItemToMarket();
            case "4" -> showAllProduct();
            case "5" -> showMostPopularProduct();
            case "6" -> deletedProductById();
            case "7" -> deletedAllProduct();
            case "8" -> end=false;
        }
    }
}
