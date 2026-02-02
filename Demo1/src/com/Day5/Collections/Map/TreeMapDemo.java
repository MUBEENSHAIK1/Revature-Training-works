package com.Day5.Collections.Map;
import java.util.*;
public class TreeMapDemo {
	public static void main(String[] args) {
		Map<Integer, String> rankMap = new TreeMap<>();
		rankMap.put(1, "Mubeen");
		rankMap.put(2, "Ravi");
		rankMap.put(3, "Ajay");
		
		System.out.println(rankMap);
	}

}
