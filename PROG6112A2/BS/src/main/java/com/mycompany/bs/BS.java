/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bs;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class BS {
private static final ArrayList<book> inventory = new ArrayList<>(); // ArrayList to store books

    // Add book
    public static void addBook(book Book) {
        inventory.add(Book);
        System.out.println("Book added successfully!");
    }

    // Display inventory
    public static void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("\n--- Book Inventory ---");
        for (book Book : inventory) {
            Book.display(); // Polymorphism in action
        }
    }

    // Search book by title
    public static book searchBook(String title) {
        for (book Book : inventory) {
            if (Book.getTitle().equalsIgnoreCase(title)) {
                return Book;
            }
        }
        return null;
    }

    // Update stock
    public static void updateStock(String title, int newStock) {
        book Book = searchBook(title);
        if (Book != null) {
            Book.setStock(newStock);
            System.out.println("Stock updated successfully.");
        } else {
            System.out.println("Book not found!");
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bookstore Management ---");
            System.out.println("1. Add Printed Book");
            System.out.println("2. Add E-Book");
            System.out.println("3. Display Inventory");
            System.out.println("4. Update Stock");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Title: ");
                    String pTitle = scan.next();
                    System.out.print("Enter Author: ");
                    String pAuthor = scan.next();
                    System.out.print("Enter Price: ");
                    double pPrice = scan.nextDouble();
                    System.out.print("Enter Stock: ");
                    int pStock = scan.nextInt();
                    System.out.print("Enter Weight (kg): ");
                    double weight = scan.nextDouble();

                    addBook(new PrintedBook(pTitle, pAuthor, pPrice, pStock, weight));
                }

                case 2 -> {
                    System.out.print("Enter Title: ");
                    String eTitle = scan.next();
                    System.out.print("Enter Author: ");
                    String eAuthor = scan.next();
                    System.out.print("Enter Price: ");
                    double ePrice = scan.nextDouble();
                    System.out.print("Enter Stock: ");
                    int eStock = scan.nextInt();
                    System.out.print("Enter File Size (MB): ");
                    double fileSize = scan.nextDouble();

                    addBook(new EBook(eTitle, eAuthor, ePrice, eStock, fileSize));
                }

                case 3 -> displayInventory();

                case 4 -> {
                    System.out.print("Enter Book Title: ");
                    String title = scan.next();
                    System.out.print("Enter New Stock: ");
                    int newStock = scan.nextInt();
                    updateStock(title, newStock);
                }

                case 5 -> System.out.println("Exiting program...");

                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        scan.close();
    }
} 
    

