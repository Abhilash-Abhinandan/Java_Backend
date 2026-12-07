package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice3 {
    public static void main(String[] args) {
        LinkedList<Integer> circle = new LinkedList<>();
        LinkedList<Integer> eliminated = new LinkedList<>();
        
        for(int count = 1; count <= 7; count++) {
        	circle.addLast(count);
        }

        for (int round = 1; round <= 7; round++) {
            if (circle.isEmpty()) {
                break;
            }
            
            for(int count = 0; count < 2; count++) {
            	circle.addLast(circle.removeFirst());
            }
            
            eliminated.addLast(circle.removeFirst());
        }

        System.out.println("Elimination order: " + eliminated);
        System.out.println("Circle empty: " + circle.isEmpty());
    }
}