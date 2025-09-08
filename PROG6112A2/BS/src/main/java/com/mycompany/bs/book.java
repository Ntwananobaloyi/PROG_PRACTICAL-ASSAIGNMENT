/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bs;

/**
 *
 * @author RC_Student_lab
 */
public class book {
  private String title;
    private String author;
    private double price;
    private int stock;

    public book(String title, String author, double price, int stock) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    // Getters (information hiding)
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    // Setters
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }

    // Method to display book details
    public void display() {
        System.out.printf("%s by %s | $%.2f | Stock: %d\n", title, author, price, stock);
       
       
    }
}
// Child class: EBook
class EBook extends book {
    private final double fileSize; // in MB

    public EBook(String title, String author, double price, int stock, double fileSize) {
        super(title, author, price, stock);
        this.fileSize = fileSize;
    }

   
    public void display() {
        super.display();
        System.out.println("   [E-Book, File Size: " + fileSize + " MB]");
    }
}

// Child class: PrintedBook
class PrintedBook extends book {
    private final double weight; // in kg

    public PrintedBook(String title, String author, double price, int stock, double weight) {
        super(title, author, price, stock);
        this.weight = weight;
    }

   
   
    public void display() {
        super.display();
        System.out.println("   [Printed Book, Weight: " + weight + " kg]");
    }
}  

