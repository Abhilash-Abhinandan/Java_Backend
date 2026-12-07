package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice1 {
    public static void main(String[] args) {
        LinkedList<String> orders = new LinkedList<>();

        orders.add("Order #501");
        orders.add("Order #502");
        orders.add("Order #503");
        orders.addFirst("Order #500");

        System.out.println("Line: " + orders);

        String firstProcessed = "none";
        String secondProcessed = "none";
        
        firstProcessed = orders.removeFirst();
        secondProcessed = orders.removeFirst();
        
        orders.addLast("Order #504");

        System.out.println("Processed: " + firstProcessed + ", " + secondProcessed);
        System.out.println("Next waiting: " + (orders.isEmpty() ? "none" : orders.getFirst()));
        System.out.println("Line after processing: " + orders);
    }
}