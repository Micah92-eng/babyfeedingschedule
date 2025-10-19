/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.babyfeedingschedule;

/**
 *
 * @author mmuka
 */

    public class BabyFeedingSchedule {

    public static void main(String[] args) {
        // Constants
        double cupSize = 0.5; // in liters
        double porridgeAmount = 2.0; // in liters
        double milkAmount = 2.0; // in liters

        // Feeding intervals
        int porridgeInterval = 45; // in minutes
        int milkInterval = 30; // in minutes

        // Calculate number of feedings
        int porridgeFeedings = (int)(porridgeAmount / cupSize); // 4 feedings
        int milkFeedings = (int)(milkAmount / cupSize); // 4 feedings

        // Total time calculation
        int totalTime = 0;

        // Alternate feedings: start with porridge
        for (int i = 0; i < porridgeFeedings + milkFeedings - 1; i++) {
            if (i % 2 == 0) {
                totalTime += porridgeInterval;
            } else {
                totalTime += milkInterval;
            }
        }

        System.out.println("Total time to finish all meals: " + totalTime + " minutes");
    }
}


   
        
    

