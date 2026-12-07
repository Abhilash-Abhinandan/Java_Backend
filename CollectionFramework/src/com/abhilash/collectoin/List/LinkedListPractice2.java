package com.abhilash.collectoin.List;

import java.util.LinkedList;

public class LinkedListPractice2 {
    public static void main(String[] args) {
        LinkedList<String> undoStack = new LinkedList<>();

        undoStack.push("Open file");
        undoStack.push("Type title");
        undoStack.push("Paste chart");
        undoStack.push("Save draft");
        
        String firstUndo = "none";
        String secondUndo = "none";
        
        firstUndo = undoStack.pop();
        secondUndo = undoStack.pop();
        
        undoStack.push("Insert table");

        System.out.println("First undo: " + firstUndo);
        System.out.println("Second undo: " + secondUndo);
        System.out.println("Undo stack: " + undoStack);
        System.out.println("Next undo candidate: " + (undoStack.isEmpty() ? "none" : undoStack.peek()));
    }
}