
package bean.corner.cafe5;

import java.util.Scanner;

public class BeanCornerCafe5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;
        int choice;
        int quantity;

        System.out.println("Welcome to Bean Corner Cafe!");
        System.out.println("----- Coffee Menu -----");

        while (true) {
            System.out.println("\n1. Hot Coffee - 2.000 OMR");
            System.out.println("2. Iced Coffee - 2.500 OMR");
            System.out.println("3. Tea - 1.000 OMR");
            System.out.println("4. Chocolate Cake - 1.500 OMR");
            System.out.println("0. Finish Order");

            System.out.print("Select an item: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next();
                continue;
            }

            if (choice == 0) {
                break;
            }

            double price = 0;
            String itemName = "";

            if (choice == 1) {
                itemName = "Hot Coffee";
                price = 2.000;
            } else if (choice == 2) {
                itemName = "Iced Coffee";
                price = 2.500;
            } else if (choice == 3) {
                itemName = "Tea";
                price = 1.000;
            } else if (choice == 4) {
                itemName = "Chocolate Cake";
                price = 1.500;
            } else {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }

            System.out.print("Enter quantity: ");

            if (input.hasNextInt()) {
                quantity = input.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a valid quantity.");
                input.next();
                continue;
            }

            if (quantity > 0) {
                double itemTotal = price * quantity;
                total = total + itemTotal;

                System.out.println(itemName + " added successfully.");
                System.out.println("Item total: " + itemTotal + " OMR");
            } else {
                System.out.println("Invalid quantity.");
            }
        }

        System.out.println("\n----- Order Confirmation -----");
        System.out.println("Total Price: " + total + " OMR");
        System.out.println("Thank you for ordering from Bean Corner Cafe!");

        input.close();
    }
}

