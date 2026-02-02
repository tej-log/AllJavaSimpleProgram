package com.practice.Program;

import java.util.HashMap;
import java.util.Map;

class Employee {

	public static void main(String args[]) {
		String str[] = { "tejas", "tejs", "ek", "tejs", "ram" };
		Map<String, Integer> map = new HashMap<>();
		for (String names : str) {
			if (map.containsKey(names)) {
				map.put(names, map.get(names) + 1);
			} else {
				map.put(names, 1);
			}
		}
		System.out.println("count the arrays names !!");
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

	}
}
//		Map<String,Integer>map = new HashMap<>();
//		for(String names:str) {
//			if(map.containsKey(names));
//			}else {
//		map.put(names, map.get(names)+1);
//			}
//	}