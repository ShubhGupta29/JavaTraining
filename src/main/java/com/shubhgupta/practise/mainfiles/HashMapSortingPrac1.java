package com.shubhgupta.practise.mainfiles;

import java.util.*;

public class HashMapSortingPrac1 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 3);
        map.put("Banana", 1);
        map.put("Cherry", 2);

        List<Map.Entry<String, Integer>> l =new ArrayList<>(map.entrySet());
        l.sort(
                Comparator.comparing(Map.Entry<String, Integer>::getValue) // defining type necessary
                        .thenComparing(Map.Entry<String, Integer>::getKey)
                        .reversed()
        );

        for (Map.Entry<String, Integer> entry : l) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


//        l.sort((o1, o2)->o1.getValue().compareTo(o2.getValue()));

    }
}
