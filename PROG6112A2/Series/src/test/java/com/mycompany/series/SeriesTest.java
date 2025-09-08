/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.series;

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
public class SeriesTest {
    
    public SeriesTest() {
    }
    
    
    
    @Test
    public void testStart() {
        System.out.println("start");
        Series instance = new Series();
        instance.start();
        
    }

    /**
     * Test of captureSeries method, of class Series.
     */
    @Test
    public void testCaptureSeries() {
        System.out.println("captureSeries");
        Series instance = new Series();
        instance.captureSeries();
        
    }

    /**
     * Test of searchSeries method, of class Series.
     */
    @Test
    public void testSearchSeries() {
        System.out.println("searchSeries");
        Series instance = new Series();
        instance.searchSeries();
       
    }

    /**
     * Test of updateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("updateSeries");
        Series instance = new Series();
        instance.updateSeries();
        
    }

    /**
     * Test of deleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("deleteSeries");
        Series instance = new Series();
        instance.deleteSeries();
       
    }

    /**
     * Test of seriesReport method, of class Series.
     */
    @Test
    public void testSeriesReport() {
        System.out.println("seriesReport");
        Series instance = new Series();
        instance.seriesReport();
        
    }

    /**
     * Test of exitSeriesApplication method, of class Series.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("exitSeriesApplication");
        Series instance = new Series();
        instance.exitSeriesApplication();
        
    }

    /**
     * Test of main method, of class Series.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Series.main(args);
       
    }
    
}
