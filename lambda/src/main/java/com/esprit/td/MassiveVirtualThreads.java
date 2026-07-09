package com.esprit.td;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MassiveVirtualThreads {

    public static void main(String[] args) throws Exception {

        long start = System.currentTimeMillis();

        try (ExecutorService executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 0; i < 10000; i++) {

                int id = i;

                executor.submit(() -> {

                    Thread.sleep(1000);

                    if (id % 1000 == 0) {
                        System.out.println("Task " + id
                                + " -> "
                                + Thread.currentThread());
                    }

                    return null;
                });
            }
        }

        System.out.println("Done in "
                + (System.currentTimeMillis() - start) + " ms");
    }
}
