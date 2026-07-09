package com.esprit.multithreading;

public class Kitchen {
    private int stove = 1;

    public synchronized void useStove(String chefName) {
        System.out.println(chefName + " is using the stove.");
        try {
            Thread.sleep(1000);  // Simulate cooking time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(chefName + " has finished cooking.");
    }
}
