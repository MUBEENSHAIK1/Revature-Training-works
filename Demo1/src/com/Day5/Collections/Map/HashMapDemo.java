package com.Day5.Collections.Map;

import java.util.*;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
	/* HashMap is a class in Java that stores data in key–value pairs, where keys are unique and values can be duplicated.
It does not maintain insertion order and allows one null key and multiple null values.*/
     Map<String,Integer> priceMap=new HashMap<>();
     priceMap.put("p1001", 100);
     priceMap.put("p1002", 200);
     priceMap.put("p1003", 300);
     priceMap.put("p1004", 400);
     
     System.out.println("Map :"+priceMap);
     
     //size(),isEmpty()
     System.out.println("Totalproducts :"+priceMap.size());
     System.out.println("IS Empty :"+priceMap.isEmpty() );
     
     //get()
     System.out.println("Price of p1002 :"+priceMap.get("p1002"));
     
     //getordefault()
     System.out.println("Price of p9999 :"+priceMap.getOrDefault("p9999",0));
     
     //containskey(),containsvalue()
     System.out.println("Has P1003 ? :" +priceMap.containsKey("p1003"));
     System.out.println("Has price 500? :"+priceMap.containsValue(500));
    
     //putIfAbsent()
     priceMap.putIfAbsent("p1003", 400);
     priceMap.putIfAbsent("p1005", 5000);
     System.out.println("After putifabsent :"+priceMap);
     
     //Replace()
     priceMap.replace("p1001", 1100);
     System.out.println("After replace :"+priceMap);
     
     //replace(key, old, new)
     boolean replaced = priceMap.replace("p1002", 200, 2500);
     System.out.println("Replacing old key :"+replaced); //true or false
     System.out.println("After conditional replace :"+priceMap);
     
     //remove key
     
     priceMap.remove("p1004");
     System.out.println("After remove p1004 :"+priceMap);
     
     //computeifabsent()
     
     priceMap.computeIfAbsent("p2000", k-> 1111);
     System.out.println("After computeifAbsent :"+priceMap);
     
     //ComputeIfPresent()
     priceMap.computeIfPresent("p1001", (k , v)->v+2000);
     System.out.println("After computeif present :"+priceMap);
     
     // compute() - runs for present or absent
     priceMap.compute("P3000", (k, v) -> (v == null) ? 3333 : v + 1);
     System.out.println("After compute P3000: " + priceMap);
     
     //merge()
     priceMap.merge("p1002", 200, Integer::sum);
     System.out.println("AFter merge p1002()+200 :"+priceMap );
     
     //keyset(),values(),entryset()
     System.out.println("Key :" +priceMap.keySet());
     System.out.println("Values : "+priceMap.values());
     
     System.out.println("Entryset    :");
     for (Entry<String, Integer> entry :priceMap.entrySet()) {
    	 System.out.println(entry.getKey() + "=>" + entry.getValue());
     }
     
     
     //foreach()
     System.out.println("Using foreach....");
     priceMap.forEach((k,v)->System.out.println("Product :" +k +" Price : "+v));
     
     //clear()
     priceMap.clear();
     System.out.println("After clear :"+priceMap);
	}
   
}
