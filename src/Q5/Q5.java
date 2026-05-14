package Q5;
import java.util.Scanner;
import java.util.ArrayList;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> orders = new ArrayList<>();
        double grandTotal = 0;

        while (true) {
            System.out.println("\n--- Menu Categories ---");
            System.out.println("1. Entree\n2. Side Dish\n3. Drink\n4. Exit & Checkout");
            int cat = sc.nextInt();
            if (cat == 4) break;

            String item = "";
            double price = 0;

            if (cat == 1) {
                System.out.println("1. Tofu Burger ($3.49)\n2. Cajun Chicken ($4.59)");
                int choice = sc.nextInt();
                item = (choice == 1) ? "Tofu Burger" : "Cajun Chicken";
                price = (choice == 1) ? 3.49 : 4.59;
            } else if (cat == 2) {
                System.out.println("1. Rice Cracker ($0.79)\n2. No-Salt Fries ($0.69)");
                int choice = sc.nextInt();
                item = (choice == 1) ? "Rice Cracker" : "No-Salt Fries";
                price = (choice == 1) ? 0.79 : 0.69;
            } else if (cat == 3) {
                System.out.println("1. Cafe Mocha ($1.99)\n2. Oolong Tea ($0.99)");
                int choice = sc.nextInt();
                item = (choice == 1) ? "Cafe Mocha" : "Oolong Tea";
                price = (choice == 1) ? 1.99 : 0.99;
            }

            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            double subtotal = price * qty;
            grandTotal += subtotal;
            orders.add(item + "\t| Qty: " + qty + "\t| Price: $" + price + "\t| Sub: $" + String.format("%.2f", subtotal));
        }

        System.out.println("\n--- FINAL ORDER SUMMARY ---");
        for (String s : orders) System.out.println(s);
        System.out.println("TOTAL DUE: $" + String.format("%.2f", grandTotal));
    }
}