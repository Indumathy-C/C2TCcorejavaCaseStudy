package com.tnsif.fooddeliverysystem.application;

import com.tnsif.fooddeliverysystem.entities.*;
import com.tnsif.fooddeliverysystem.services.*;
import java.util.*;

public class FoodDeliveryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Restaurant> restaurants = new ArrayList<>();
        List<Customer> customers = new ArrayList<>();
        List<Order> orders = new ArrayList<>();
        List<DeliveryPerson> deliveryPersons = new ArrayList<>();

        AdminService adminService = new AdminService(restaurants, orders, deliveryPersons);
        CustomerService customerService = new CustomerService(customers, restaurants, orders);

        while (true) {
            System.out.println("\n1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    adminMenu(sc, adminService);
                    break;
                case 2:
                    customerMenu(sc, customerService);
                    break;
                case 3:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void adminMenu(Scanner sc, AdminService adminService) {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Restaurant");
            System.out.println("2. Add Food Item to Restaurant");
            System.out.println("3. Remove Food Item from Restaurant");
            System.out.println("4. View Restaurants and Menus");
            System.out.println("5. View Orders");
            System.out.println("6. Add Delivery Person");
            System.out.println("7. Assign Delivery Person to Order");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    System.out.print("Enter Restaurant ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Enter Restaurant Name: ");
                    String rname = sc.next();
                    adminService.addRestaurant(rid, rname);
                    break;
                case 2:
                    System.out.print("Enter Restaurant ID: ");
                    rid = sc.nextInt();
                    System.out.print("Enter Food Item ID: ");
                    int fid = sc.nextInt();
                    System.out.print("Enter Food Item Name: ");
                    String fname = sc.next();
                    System.out.print("Enter Food Item Price: ");
                    double price = sc.nextDouble();
                    adminService.addFoodItemToRestaurant(rid, new FoodItem(fid, fname, price));
                    break;
                case 3:
                    System.out.print("Enter Restaurant ID: ");
                    rid = sc.nextInt();
                    System.out.print("Enter Food Item ID to remove: ");
                    fid = sc.nextInt();
                    adminService.removeFoodItemFromRestaurant(rid, fid);
                    break;
                case 4:
                    adminService.viewRestaurantsAndMenus();
                    break;
                case 5:
                    adminService.viewOrders();
                    break;
                case 6:
                    System.out.print("Enter Delivery Person ID: ");
                    int did = sc.nextInt();
                    System.out.print("Enter Delivery Person Name: ");
                    String dname = sc.next();
                    System.out.print("Enter Contact No.: ");
                    long dcontact = sc.nextLong();
                    adminService.addDeliveryPerson(did, dname, dcontact);
                    break;
                case 7:
                    System.out.print("Enter Order ID: ");
                    int oid = sc.nextInt();
                    System.out.print("Enter Delivery Person ID: ");
                    did = sc.nextInt();
                    adminService.assignDeliveryPerson(oid, did);
                    break;
                case 8:
                    System.out.println("Exiting Admin Module...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void customerMenu(Scanner sc, CustomerService customerService) {
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Add Customer");
            System.out.println("2. View Food Items");
            System.out.println("3. Add Food to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            System.out.println("6. View Orders");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter Username: ");
                    String uname = sc.next();
                    System.out.print("Enter Contact No.: ");
                    long contact = sc.nextLong();
                    customerService.addCustomer(uid, uname, contact);
                    break;
                case 2:
                    customerService.viewFoodItems();
                    break;
                case 3:
                    System.out.print("Enter Customer ID: ");
                    uid = sc.nextInt();
                    System.out.print("Enter Restaurant ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Enter Food Item ID: ");
                    int fid = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    customerService.addFoodToCart(uid, rid, fid, qty);
                    break;
                case 4:
                    System.out.print("Enter Customer ID: ");
                    uid = sc.nextInt();
                    customerService.viewCart(uid);
                    break;
                case 5:
                    System.out.print("Enter Customer ID: ");
                    uid = sc.nextInt();
                    customerService.placeOrder(uid);
                    break;
                case 6:
                    System.out.print("Enter Customer ID: ");
                    uid = sc.nextInt();
                    customerService.viewOrders(uid);
                    break;
                case 7:
                    System.out.println("Exiting Customer Module...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
