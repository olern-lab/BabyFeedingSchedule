package vu.babyfeedingschedule;

public class BabyFeedingSchedule {

    public static void main(String[] args) {
        // Baby cup size in liters
        double cupSize = 0.5;

        // Total available food in liters
        double porridgeLiters = 2.0;
        double milkLiters = 2.0;

        // Feeding intervals in minutes
        int porridgeInterval = 45;
        int milkInterval = 30;

        // Calculate number of feeds
        int porridgeFeeds = (int) Math.ceil(porridgeLiters / cupSize);
        int milkFeeds = (int) Math.ceil(milkLiters / cupSize);

        // Calculate total time
        int totalPorridgeTime = porridgeFeeds * porridgeInterval;
        int totalMilkTime = milkFeeds * milkInterval;
        int totalTime = totalPorridgeTime + totalMilkTime;

        // Display results
        System.out.println("Total time to finish porridge: " + totalPorridgeTime + " minutes");
        System.out.println("Total time to finish milk: " + totalMilkTime + " minutes");
        System.out.println("Total time to finish both porridge and milk: " + totalTime + " minutes");
    }
}
