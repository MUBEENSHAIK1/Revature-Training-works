package com.Day5.Collections.Map;
import java.util.*;

public class LinkedHashMapDemo {

    public static void main(String[] args) {
        Map<Integer, String> empMap = new LinkedHashMap<>();

        empMap.put(1, "Ali");
        empMap.put(2, "Sara");
        empMap.put(3, "John");

        System.out.println(empMap);
    }
}
