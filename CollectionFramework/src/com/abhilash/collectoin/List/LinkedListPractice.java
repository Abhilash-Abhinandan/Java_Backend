package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice {
    public static void main(String[] args) {
        LinkedList<String> recentlyViewed = new LinkedList<>();

        recentlyViewed.add("Notebook");
        recentlyViewed.add("Pen");
        recentlyViewed.add("Eraser");

        System.out.println("Recently viewed: " + recentlyViewed);
        System.out.println("Size: " + recentlyViewed.size());
        System.out.println("First: " + (recentlyViewed.isEmpty() ? "none" : recentlyViewed.getFirst()));
        System.out.println("Last: " + (recentlyViewed.isEmpty() ? "none" : recentlyViewed.getLast()));
    }
}