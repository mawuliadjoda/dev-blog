package com.esprit.multithreading.account;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount = new BankAccount();

        Thread t1 = new Thread(() -> bankAccount.withdraw(700), "Thread 1");
        Thread t2 = new Thread(() -> bankAccount.withdraw(700), "Thread 2");
        Thread t3 = new Thread(() -> bankAccount.withdraw(400), "Thread 3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final balance = "+ bankAccount.getBalance());
    }
}
