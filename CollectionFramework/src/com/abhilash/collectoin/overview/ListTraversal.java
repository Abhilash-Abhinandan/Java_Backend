package com.abhilash.collectoin.overview;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

// RandomAccess maker (need to explore)
public class ListTraversal {
    static long sum(List<Integer> values) {
        long total = 0;
        if (values instanceof RandomAccess) {
            for (int i = 0; i < values.size(); i++) total += values.get(i);
        } else {
            for (Iterator<Integer> it = values.iterator(); it.hasNext(); ) total += it.next();
        }
        return total;
    }
}