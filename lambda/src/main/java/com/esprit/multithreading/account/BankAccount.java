package com.esprit.multithreading.account;

/*public class BankAccount {
    private int balance = 1000;

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            balance = balance - amount;

            System.out.println(Thread.currentThread().getName() + " withdraw " + amount + ", balance " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " insufficient funds");
        }

    }

    public int getBalance() {
        return balance;
    }
}
*/

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance = 1000;

   Lock lock = new ReentrantLock();

    public  void withdraw(int amount) {
        lock.lock();
        try {

            if (balance >= amount) {

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                balance = balance - amount;

                System.out.println(Thread.currentThread().getName() + " withdraw " + amount + ", balance " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " insufficient funds");
            }

        } finally {
            lock.unlock();
        }


    }

    public int getBalance() {
        return balance;
    }

}