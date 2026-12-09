package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice4 {
	
    static final int CAPACITY = 4;
    static LinkedList<String> pages = new LinkedList<>();

    public static void main(String[] args) {
    	
        visit("Profile");
        visit("Cart");
        visit("Search");
        visit("Product");
        visit("Cart");
        visit("Checkout");
        visit("Search");
        visit("Help");
    }

    static void visit(String page) {
    	
    	if(pages.remove(page)) {
    		System.out.println("Moved to front: " + page);
    	} else {
            System.out.println("Viewed new: " + page);
        }
    	
    	pages.addFirst(page);
    	
    	if(pages.size() > CAPACITY) {
    		String evicted = pages.removeLast();
    		System.out.println("Evicted: " + evicted);
    	}
    	
    	System.out.println("Cache: " + pages);
    	
    }
}