package com.esprit.interview;

import java.time.LocalDateTime;

public class RateLimiter {

    public RateLimiter(){
        return;
    }

    int retryTime = 0;

    public  boolean rateLimiter(LocalDateTime time, int rateLimit) {

        for (int i = 0; i <= rateLimit; i++) {

        }



        return false;
    }

    public void callMethod() {
        System.out.println("call");
    }
}
