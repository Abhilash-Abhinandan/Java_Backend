package com.abhilash.collectoin.overview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Optional Operations
public class OptionalOperations {
    public static void main(String[] args) {
        List<String> source = new ArrayList<>(List.of("draft"));
        List<String> view = Collections.unmodifiableList(source);
        List<String> snapshot = List.copyOf(source);

        source.add("approved");
        source.add("approved0");
        
        System.out.println(view);     // [draft, approved]
        System.out.println(snapshot); // [draft]

        try {
            view.add("paid");
        } catch (UnsupportedOperationException ex) {
            System.out.println("view is read-only");
        }
    }
}
