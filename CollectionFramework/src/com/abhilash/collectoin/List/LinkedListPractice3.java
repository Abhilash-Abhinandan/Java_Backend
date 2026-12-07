package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice3 {
    public static void main(String[] args) {
        LinkedList<Integer> circle = new LinkedList<>();
        LinkedList<Integer> eliminated = new LinkedList<>();

        circle.addLast(1);
        circle.addLast(2);
        circle.addLast(3);
        circle.addLast(4);
        circle.addLast(5);
        circle.addLast(6);
        circle.addLast(7);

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