/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.bs;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class BSTest {
    
    public BSTest() {
    }

   
    /**
     * Test of addBook method, of class BS.
     */
    @org.junit.jupiter.api.Test
    public void testAddBook() {
        System.out.println("addBook");
        book Book = null;
        BS.addBook(Book);
        
    }

    /**
     * Test of displayInventory method, of class BS.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayInventory() {
        System.out.println("displayInventory");
        BS.displayInventory();
        
    }

    /**
     * Test of searchBook method, of class BS.
     */
    @org.junit.jupiter.api.Test
    public void testSearchBook() {
        System.out.println("searchBook");
        String title = "book";
        book expResult = null;
        book result = BS.searchBook(title);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of updateStock method, of class BS.
     */
    @org.junit.jupiter.api.Test
    public void testUpdateStock() {
        System.out.println("updateStock");
        String title = "book";
        int newStock = 0;
        BS.updateStock(title, newStock);
        
    }

    /**
     * Test of main method, of class BS.
     */
    @org.junit.jupiter.api.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        BS.main(args);
       
    }
    
}
