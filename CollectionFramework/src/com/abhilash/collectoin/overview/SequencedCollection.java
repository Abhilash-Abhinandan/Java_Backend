package com.abhilash.collectoin.overview;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.SequencedMap;
import java.util.SequencedSet;

public class SequencedCollection {
    public static void main(String[] args) {
        SequencedSet<String> signups = new LinkedHashSet<>();
        signups.add("asha");
        signups.add("ravi");
        signups.addFirst("founder");
        System.out.println(signups.getFirst());        // founder
        System.out.println(signups.reversed());        // [ravi, asha, founder]

        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("blue", 10);
        scores.put("green", 20);
        System.out.println(scores.firstEntry());       // blue=10
        scores.putFirst("green", 25);                 // reposition existing key
        System.out.println(scores.sequencedKeySet());  // [green, blue]
    }
}
