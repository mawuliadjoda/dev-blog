package com.esprit.multithreading;

public class ChefSynchronizedMethodExample {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        Kitchen kitchen = new Kitchen();


        // Manual creating thread
        /*
        Thread chef1 = new Thread(() -> kitchen.useStove("Chef 1"));
        Thread chef2 = new Thread(() -> kitchen.useStove("Chef 2"));
        Thread chef3 = new Thread(() -> kitchen.useStove("Chef 3"));
        Thread chef4 = new Thread(() -> kitchen.useStove("chef 4"));

        chef1.start();
        chef2.start();
        chef3.start();
        chef4.start();

         */

        // using virtual Thread

        Thread chef1 = Thread.startVirtualThread(() -> kitchen.useStove("Chef 1"));
        Thread chef2 = Thread.startVirtualThread(() -> kitchen.useStove("Chef 2"));
        Thread chef3 = Thread.startVirtualThread(() -> kitchen.useStove("Chef 3"));
        Thread chef4 = Thread.startVirtualThread(() -> kitchen.useStove("chef 4"));


        // join() Permet de continuer l'excution de "Restaurant closed" que quand les thread ont finit leur operation
        chef1.join();
        chef2.join();
        chef3.join();
        chef4.join();

        System.out.println("Restaurant closed.");

        System.out.println("\nDuration : " + (System.currentTimeMillis() - start) + "ms" );

    }
}
