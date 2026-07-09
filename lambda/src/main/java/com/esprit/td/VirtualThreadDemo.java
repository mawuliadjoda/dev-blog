package com.esprit.td;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadDemo {
    static void main(String[] args) throws Exception {
        java21virtualThreadApproach();
        //classicApproach();
    }
    private static void classicApproach() throws InterruptedException, ExecutionException {
        long start = System.currentTimeMillis();
        try (ExecutorService executorService = Executors.newFixedThreadPool(3)) {

            Future<String> equities = executorService.submit(() -> load("Equities"));
            Future<String> bonds = executorService.submit(() -> load("Bonds"));
            Future<String> derivatives = executorService.submit(() -> load("Derivatives"));

            System.out.println(equities.get());
            System.out.println(bonds.get());
            System.out.println(derivatives.get());

            executorService.shutdown();
        }
        System.out.println("\nDuration : " + (System.currentTimeMillis() - start) + "ms" );

    }

    private static void java21virtualThreadApproach() throws InterruptedException, ExecutionException {
        long start = System.currentTimeMillis();
        //ExecutorService executor  = Thread.startVirtualThread()
        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {

            Future<String> equities = executorService.submit(() -> load("Equities"));
            Future<String> bonds = executorService.submit(() -> load("Bonds"));
            Future<String> derivatives = executorService.submit(() -> load("Derivatives"));

            System.out.println(equities.get());
            System.out.println(bonds.get());
            System.out.println(derivatives.get());
        }
        System.out.println("\nDuration : " + (System.currentTimeMillis() - start) + "ms" );
    }

    static String load(String financialProduct) {
        try {
            System.out.println(financialProduct + " started on "+ Thread.currentThread());
            Thread.sleep(3000); // simulate service call
            System.out.println(financialProduct + " finished ");
            return financialProduct + " data";
        } catch (Exception exception) {
            throw new RuntimeException(" error while loading "+financialProduct);
        }
    }
}
