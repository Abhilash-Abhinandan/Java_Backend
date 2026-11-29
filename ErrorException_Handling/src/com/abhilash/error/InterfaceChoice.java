package com.abhilash.error;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InterfaceChoice {
    public static void main(String[] args) {
        List<String> auditLines = new ArrayList<>();
        auditLines.add("created");
        auditLines.add("charged");
        System.out.println(auditLines.get(1));        // charged

        Set<String> processedIds = new HashSet<>();
        System.out.println(processedIds.add("evt-1")); // true
        System.out.println(processedIds.add("evt-1")); // false

        Deque<String> work = new ArrayDeque<>();
        work.addLast("parse");
        work.addLast("index");
        System.out.println(work.removeFirst());       // parse

        Collection<String> batch = auditLines;
        System.out.println(batch.size());             // 2
    }
}