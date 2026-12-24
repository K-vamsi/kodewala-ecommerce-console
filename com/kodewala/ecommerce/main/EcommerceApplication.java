package com.kodewala.ecommerce.main;

import com.kodewala.ecommerce.model.*;
import com.kodewala.ecommerce.repository.*;
import com.kodewala.ecommerce.service.*;
import java.util.*;

public class EcommerceApplication {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ProductService ps = new ProductService(new ProductRepository());
        CustomerService cs = new CustomerService(new CustomerRepository());
        CartService cart = new CartService(new CartRepository(), ps);
        OrderService os = new OrderService(new OrderRepository(), cart, ps);

        while (true) {
            System.out.println("\n=== MAIN MENU ===\n1. Admin\n2. Customer\n3. Exit");
            switch (readLine("Choice: ")) {
                case "1": adminMenu(ps, cs, os); break;
                case "2": customerMenu(ps, cs, cart, os); break;
                case "3": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void adminMenu(ProductService ps, CustomerService cs, OrderService os) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---\n1. Add  2. View  3. Search  4. Update  5. Delete  6. Customers  7. Orders  8. Exit");
            try {
                switch (readLine("Choice: ")) {
                    case "1":
                        ps.addProduct(new Product(readInt("ID: "), readLine("Name: "), readLine("Category: "),
                                readLine("Brand: "), readDouble("Price: "), readInt("Stock: ")));
                        break;
                    case "2": ps.getAllProductsSortedByPrice().forEach(System.out::println); break;
                    case "3": searchProducts(ps); break;
                    case "4":
                        ps.updateProduct(readInt("ID: "), readLine("Name: "), readLine("Category: "),
                                readLine("Brand: "), readDouble("Price: "), readInt("Stock: "));
                        break;
                    case "5": ps.deleteProduct(readInt("ID: ")); break;
                    case "6": cs.getAllCustomers().forEach(System.out::println); break;
                    case "7": os.getAllOrders().forEach(System.out::println); break;
                    case "8": return;
                    default: System.out.println("Invalid option.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void customerMenu(ProductService ps, CustomerService cs, CartService cart, OrderService os) {
        Integer loggedInId = null;
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---" + (loggedInId != null ? " [ID: " + loggedInId + "]" : ""));
            System.out.println("1. Register  2. Login  3. View  4. Search  5. Add Cart  6. View Cart  7. Remove  8. Order  9. My Orders  10. Cancel  11. Logout");
            try {
                String choice = readLine("Choice: ");
                if (choice.equals("11")) return;
                if (choice.equals("1")) {
                    cs.register(new Customer(readInt("ID: "), readLine("Name: "), readLine("Email: "),
                            readLine("Mobile: "), readLine("Address: ")));
                } else if (choice.equals("2")) {
                    int id = readInt("ID: ");
                    cs.getById(id);
                    loggedInId = id;
                } else if (choice.equals("3")) {
                    ps.getAllProductsSortedByPrice().forEach(System.out::println);
                } else if (choice.equals("4")) {
                    searchProducts(ps);
                } else if (loggedInId == null) {
                    System.out.println("Login first (option 2).");
                } else {
                    switch (choice) {
                        case "5": cart.addToCart(loggedInId, readInt("Product ID: "), readInt("Qty: ")); break;
                        case "6":
                            cart.viewCart(loggedInId).forEach(System.out::println);
                            System.out.printf("Total: Rs. %.2f%n", cart.calculateTotal(loggedInId));
                            break;
                        case "7": cart.removeItem(loggedInId, readInt("Product ID: ")); break;
                        case "8": System.out.println("Placed: " + os.placeOrder(loggedInId)); break;
                        case "9": os.getOrdersByCustomer(loggedInId).forEach(System.out::println); break;
                        case "10": os.cancelOrder(readLine("Order ID: "), loggedInId); break;
                        default: System.out.println("Invalid option.");
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void searchProducts(ProductService ps) {
        String name = readLine("Name (blank skip): ");
        String cat = readLine("Category (blank skip): ");
        String brand = readLine("Brand (blank skip): ");
        String minS = readLine("Min price (blank skip): ");
        String maxS = readLine("Max price (blank skip): ");
        Double min = minS.isBlank() ? null : Double.parseDouble(minS);
        Double max = maxS.isBlank() ? null : Double.parseDouble(maxS);
        ps.search(name, cat, brand, min, max).forEach(System.out::println);
    }

    private static String readLine(String p) { System.out.print(p); return scanner.nextLine().trim(); }
    private static int readInt(String p) { return Integer.parseInt(readLine(p)); }
    private static double readDouble(String p) { return Double.parseDouble(readLine(p)); }
}
