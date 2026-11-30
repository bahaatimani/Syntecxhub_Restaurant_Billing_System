package com.syntecxhub.restaurantbilling;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RestaurantBillingSystem {
    private final List<MenuItem> menuItems = new ArrayList<>();
    private final List<OrderItem> orderItems = new ArrayList<>();
    private double taxRatePercent = 5.0;

    public static void main(String[] args) {
        RestaurantBillingSystem system = new RestaurantBillingSystem();
        system.run();
    }

    private RestaurantBillingSystem() {
        menuItems.add(new MenuItem("Margherita", "Pizza", 10.50));
        menuItems.add(new MenuItem("Pepperoni", "Pizza", 12.00));
        menuItems.add(new MenuItem("Vegetarian", "Pizza", 11.50));

        menuItems.add(new MenuItem("Classic Burger", "Burgers", 9.50));
        menuItems.add(new MenuItem("Cheeseburger", "Burgers", 10.50));

        menuItems.add(new MenuItem("Water", "Beverages", 1.50));
        menuItems.add(new MenuItem("Coffee", "Beverages", 3.00));
        menuItems.add(new MenuItem("Lemonade", "Beverages", 2.50));
        menuItems.add(new MenuItem("Cola", "Beverages", 2.00));
        menuItems.add(new MenuItem("Orange Soda", "Beverages", 2.00));

        menuItems.add(new MenuItem("Chocolate Cake", "Desserts", 5.00));
        menuItems.add(new MenuItem("Ice Cream", "Desserts", 4.00));
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== RESTAURANT BILLING SYSTEM ===");
            System.out.println("1. View menu");
            System.out.println("2. Add a menu item");
            System.out.println("3. Remove a menu item");
            System.out.println("4. Add item to bill");
            System.out.println("5. Print receipt");
            System.out.println("6. Change tax rate");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                	displayMenu();
                    break;
                case "2":
                	addMenuItem(scanner);
                    break;
                case "3":
                	removeMenuItem(scanner);
                    break;
                case "4":
                	addItemToBill(scanner);
                    break;
                case "5":
                	printReceipt();
                    break;
                case "6":
                	changeTaxRate(scanner);
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter a listed option.");
            }
        }

        scanner.close();
    }
    
    
    private void displayMenu() {
        String[] categories = {"Pizza", "Burgers", "Beverages", "Desserts"};
        int itemNumber = 1;

        for (String category : categories) {
            System.out.println("\n--- " + category + " ---");
            boolean foundItem = false;

            for (MenuItem item : menuItems) {
                if (item.getCategory().equalsIgnoreCase(category)) {
                    System.out.printf("%d. %-20s $%.2f%n",
                            itemNumber,
                            item.getName(),
                            item.getPrice());
                    itemNumber++;
                    foundItem = true;
                }
            }

            if (!foundItem) {
                System.out.println("No items yet.");
            }
        }
    }
    
    
    
    
    private void addMenuItem(Scanner scanner) {
        System.out.println("\nChoose a category:");
        System.out.println("1. Pizza");
        System.out.println("2. Burgers");
        System.out.println("3. Beverages");
        System.out.println("4. Desserts");
        System.out.print("Category: ");

        int categoryChoice;
        try {
            categoryChoice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a number from 1 to 4.");
            return;
        }

        String category;
        switch (categoryChoice) {
            case 1:
                category = "Pizza";
                break;
            case 2:
                category = "Burgers";
                break;
            case 3:
                category = "Beverages";
                break;
            case 4:
                category = "Desserts";
                break;
            default:
                System.out.println("Choose a category from 1 to 4.");
                return;
        }

        System.out.print("Item name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Item name cannot be blank.");
            return;
        }

        for (MenuItem item : menuItems) {
            if (item.getName().equalsIgnoreCase(name)) {
                System.out.println("That item is already on the menu.");
                return;
            }
        }

        System.out.print("Price in dollars: ");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid price, such as 4.50.");
            return;
        }

        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            System.out.println("Price must be greater than zero.");
            return;
        }

        menuItems.add(new MenuItem(name, category, price));
        System.out.printf("%s added under %s for $%.2f.%n", name, category, price);
    }
    
    
    
    
    private void removeMenuItem(Scanner scanner) {
        if (menuItems.isEmpty()) {
            System.out.println("The menu is empty.");
            return;
        }

        displayMenu();
        System.out.print("Enter the menu item number to remove (0 to cancel): ");

        int itemNumber;
        try {
            itemNumber = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid menu item number.");
            return;
        }

        if (itemNumber == 0) {
            System.out.println("Removal cancelled.");
            return;
        }

        MenuItem item = findMenuItemByNumber(itemNumber);

        if (item == null) {
            System.out.println("That menu item number does not exist.");
            return;
        }

        menuItems.remove(item);
        System.out.println(item.getName() + " removed from the menu.");
    }

    private MenuItem findMenuItemByNumber(int itemNumber) {
        String[] categories = {"Pizza", "Burgers", "Beverages", "Desserts"};
        int currentNumber = 1;

        for (String category : categories) {
            for (MenuItem item : menuItems) {
                if (item.getCategory().equalsIgnoreCase(category)) {
                    if (currentNumber == itemNumber) {
                        return item;
                    }
                    currentNumber++;
                }
            }
        }

        return null;
    }
    
    
    
    
    
    private void addItemToBill(Scanner scanner) {
        if (menuItems.isEmpty()) {
            System.out.println("The menu is empty. Add a menu item first.");
            return;
        }

        displayMenu();
        System.out.print("Enter a menu item number (0 to cancel): ");

        int itemNumber;
        try {
            itemNumber = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid menu item number.");
            return;
        }

        if (itemNumber == 0) {
            System.out.println("No item added.");
            return;
        }

        MenuItem item = findMenuItemByNumber(itemNumber);

        if (item == null) {
            System.out.println("That menu item number does not exist.");
            return;
        }

        System.out.print("Quantity: ");
        int quantity;
        try {
            quantity = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole-number quantity.");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        orderItems.add(new OrderItem(item, quantity));
        System.out.printf("Added %d x %s to the bill ($%.2f).%n",
                quantity, item.getName(), item.getPrice() * quantity);
    }
    
    
    
    private void printReceipt() {
        if (orderItems.isEmpty()) {
            System.out.println("There are no items on the bill.");
            return;
        }

        Receipt receipt = new Receipt(orderItems, taxRatePercent);
        receipt.printReceipt();
        orderItems.clear();
    }
    
    
    
    private void changeTaxRate(Scanner scanner) {
        System.out.printf("Current tax rate: %.2f%%%n", taxRatePercent);
        System.out.print("Enter a tax rate from 0 to 100: ");

        double newRate;
        try {
            newRate = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number, such as 5 or 8.5.");
            return;
        }

        if (newRate < 0 || newRate > 100
                || Double.isNaN(newRate) || Double.isInfinite(newRate)) {
            System.out.println("Tax rate must be between 0 and 100.");
            return;
        }

        taxRatePercent = newRate;
        System.out.printf("Tax rate updated to %.2f%%.%n", taxRatePercent);
    }
    
    
    
    
    
    
}