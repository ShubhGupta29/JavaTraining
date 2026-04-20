package com.shubhgupta.practise.mainfiles;

import java.util.*;

import static com.shubhgupta.practise.service.PracUtils.lineChange;
import static com.shubhgupta.practise.service.PracUtils.localPrint;

public class HashMapSorting {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 3);
        map.put("Banana", 1);
        map.put("Cherry", 2);

        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());
        localPrint("entry list" + entryList);
        entryList.sort((o1, o2) -> o1.getValue().compareTo(o2.getValue()));

        for (Map.Entry<String, Integer> e : entryList) {
            lineChange();
            localPrint(e.getKey() + " : " + e.getValue());
        }
    }
}
