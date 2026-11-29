/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package citynames;

import java.util.Arrays;

/**
 *
 * @author BCSambo
 */
public class Citynames {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
        // Original array of cities
        String[] cities = {
            "Pretoria", "Los Angeles", "Johannesburg",
            "Houston", "Limpopo", "Bloemfontein",
            "Welcom", "Chicago"
        };

        // Copy first five cities into a new array
        String[] firstFiveCities = Arrays.copyOfRange(cities, 0, 5);

        // Print the new array
        System.out.println("First five cities:");
        for (String city : firstFiveCities) {
            System.out.println(city);
        }
  
    }
    
}
