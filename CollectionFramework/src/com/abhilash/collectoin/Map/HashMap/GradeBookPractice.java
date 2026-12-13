package com.abhilash.collectoin.Map.HashMap;

import java.util.*;

public class GradeBookPractice {

    public static void main(String[] args) {

        Map<String, Integer> grades = new HashMap<>();
        grades.put("Alice",   85);
        grades.put("Bob",     45);
        grades.put("Charlie", 72);
        grades.put("Diana",   0); 
        grades.put("Eve",     58);
        grades.put("Frank",   0);
        grades.put("Grace",   100);

        System.out.println("Original: " + grades);

        // ---- Task 1: print every entry as "name -> score" ----
        // TODO: use entrySet() and a for-each loop
        // EXPECTED:
        //   Alice -> 85
        //   Bob -> 45
        //   ... (order may vary in HashMap)
        for(Map.Entry<String, Integer> entry : grades.entrySet()) {
        	System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        // ---- Task 2: give every student +5 bonus points ----
        // TODO: use entry.setValue(...)
        // EXPECTED (conceptually):
        //   Alice=90, Bob=50, Charlie=77, Diana=5, Eve=63, Frank=5, Grace=95
        for(Map.Entry<String, Integer> entry : grades.entrySet()) {
        	entry.setValue(entry.getValue() + 5);
        }
        System.out.println("\nAfter +5 bonus: " + grades);

        // ---- Task 3: cap every score at 100 (no one exceeds 100) ----
        // TODO: use entry.setValue(...) only when needed
        // EXPECTED: same as above (nobody hit 100 after +5 here — but write it anyway)
        for(Map.Entry<String, Integer> entry : grades.entrySet()) {
        	if(entry.getValue() > 100) {
        		entry.setValue(100);
        	}
        }
        System.out.println("\nAfter cap: " + grades);
        // ---- Task 4: remove all students with score 0 ----
        // TODO: use the EXPLICIT Iterator and it.remove()
        // DO NOT use grades.remove(...) inside a for-each — you'll get CME
        // EXPECTED: {Alice=90, Bob=50, Charlie=77, Eve=63, Grace=95}
        Iterator<Map.Entry<String, Integer>> it1 = grades.entrySet().iterator();
        while(it1.hasNext()) {
        	Map.Entry<String, Integer> entry = it1.next();
        	
        	if(entry.getValue() == 0) {
        		it1.remove();
        	}
        }
        System.out.println("\nAfter removing zeros: " + grades);

        // ---- Task 5: inside ONE loop, do both:
        //   - remove anyone whose score < 55  (fail)
        //   - bump anyone with score in [55, 60] up to 60 (curved pass)
        // TODO: use Iterator + it.remove() + entry.setValue()
        // EXPECTED: {Alice=90, Charlie=77, Eve=60, Grace=95}
        Iterator<Map.Entry<String, Integer>> it2 = grades.entrySet().iterator();
        while(it2.hasNext()) {
        	Map.Entry<String, Integer> entry = it2.next();
        	
        	int score = entry.getValue();
        	if(score < 55) {
        		it2.remove();
        	} else if(score >= 55 && score < 60) {
        		entry.setValue(60);
        	}
        }
        System.out.println("\nAfter fail-removal + curve: " + grades);

        // ---- Task 6 (TRAP): try this and observe the exception ----
        // Uncomment ONLY when you're ready to see the failure.
        // for (Map.Entry<String, Integer> e : grades.entrySet()) {
        //     if (e.getValue() < 80) {
        //         grades.remove(e.getKey());   // 💥 ConcurrentModificationException
        //     }
        // }

        // ---- Task 7 (BONUS): sort the surviving students by score, highest first ----
        // TODO: stream over entrySet(), sort with Map.Entry.comparingByValue(reverseOrder())
        // EXPECTED:
        //   Grace=95
        //   Alice=90
        //   Charlie=77
        //   Eve=60
        System.out.println("\nRanking:");
        // your code here
    }
}