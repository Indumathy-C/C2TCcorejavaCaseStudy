package com.tnsif.fooddeliverysystem.services;

import com.tnsif.fooddeliverysystem.entities.*;

import java.util.*;

public class CustomerService {
    private List<Customer> customers;
    private List<Restaurant> restaurants;
    private List<Order> orders;
    private int orderCounter = 1;

    public CustomerService(List<Customer> customers, List<Restaurant> restaurants, List<Order> orders) {
        this.customers = customers;
        this.restaurants = restaurants;
        this.orders = orders;
    }

    public void addCustomer(int id, String name, long contactNo) {
        customers.add(new Customer(id, name, contactNo));
        System.out.println("Customer created successfully!");
    }

    public void viewFoodItems() {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        System.out.println("Restaurants and Menus:");
        for (Restaurant res : restaurants) {
            System.out.println(res);
        }
    }

    public void addFoodToCart(int customerId, int restaurantId, int foodItemId, int quantity) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        for (Restaurant res : restaurants) {
            if (res.getId() == restaurantId) {
                for (FoodItem item : res.getMenu()) {
                    if (item.getId() == foodItemId) {
                        customer.getCart().addItem(item, quantity);
                        System.out.println("Food item added to cart!");
                        return;
                    }
                }
                System.out.println("Food item not found!");
                return;
            }
        }
        System.out.println("Restaurant not found!");
    }

    public void viewCart(int customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }
        System.out.println(customer.getCart());
    }

    public void placeOrder(int customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        Order order = new Order(orderCounter++, customer);
        for (Map.Entry<FoodItem, Integer> entry : customer.getCart().getItems().entrySet()) {
            order.addItem(entry.getKey(), entry.getValue());
        }
        orders.add(order);
        System.out.println("Order placed successfully! Your order ID is: " + order.getOrderId());
    }

    public void viewOrders(int customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        for (Order order : orders) {
            if (order.getCustomer().getUserId() == customerId) {
                System.out.println(order);
            }
        }
    }

    private Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getUserId() == id)
                return c;
        }
        return null;
    }
}