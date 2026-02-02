package com.nt.tejsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Simple {

	public static void main(String[] args) {
		String str = "Tejad Patil";
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}

		}
		System.out.println("count the character in a String::");
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getValue() > 1);
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}
	}
}