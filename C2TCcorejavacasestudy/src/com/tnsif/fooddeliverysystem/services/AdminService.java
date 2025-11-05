package com.tnsif.fooddeliverysystem.services;

import com.tnsif.fooddeliverysystem.entities.*;
import java.util.*;

public class AdminService {
    private List<Restaurant> restaurants;
    private List<Order> orders;
    private List<DeliveryPerson> deliveryPersons;

    public AdminService(List<Restaurant> restaurants, List<Order> orders, List<DeliveryPerson> deliveryPersons) {
        this.restaurants = restaurants;
        this.orders = orders;
        this.deliveryPersons = deliveryPersons;
    }

    public void addRestaurant(int id, String name) {
        restaurants.add(new Restaurant(id, name));
        System.out.println("Restaurant added successfully!");
    }

    public void addFoodItemToRestaurant(int restaurantId, FoodItem foodItem) {
        for (Restaurant res : restaurants) {
            if (res.getId() == restaurantId) {
                res.addFoodItem(foodItem);
                System.out.println("Food item added successfully!");
                return;
            }
        }
        System.out.println("Restaurant not found!");
    }

    public void removeFoodItemFromRestaurant(int restaurantId, int foodItemId) {
        for (Restaurant res : restaurants) {
            if (res.getId() == restaurantId) {
                res.removeFoodItem(foodItemId);
                System.out.println("Food item removed successfully!");
                return;
            }
        }
        System.out.println("Restaurant not found!");
    }

    public void viewRestaurantsAndMenus() {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }
        System.out.println("Restaurants and Menus:");
        for (Restaurant res : restaurants) {
            System.out.println(res);
        }
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    public void addDeliveryPerson(int id, String name, long contactNo) {
        deliveryPersons.add(new DeliveryPerson(id, name, contactNo));
        System.out.println("Delivery person added successfully!");
    }

    public void assignDeliveryPerson(int orderId, int deliveryPersonId) {
        Order order = null;
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                order = o;
                break;
            }
        }

        if (order == null) {
            System.out.println("Order not found!");
            return;
        }

        for (DeliveryPerson dp : deliveryPersons) {
            if (dp.getDeliveryPersonId() == deliveryPersonId) {
                order.setDeliveryPerson(dp);
                System.out.println("Delivery person assigned to order successfully!");
                return;
            }
        }
        System.out.println("Delivery person not found!");
    }
}