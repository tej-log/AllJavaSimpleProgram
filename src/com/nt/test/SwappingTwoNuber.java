package com.nt.test;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class SwappingTwoNuber {
	//writer a java program print the character count in a string
	public static void main(String[] args) {
		String str = "tea";
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (map.containsKey(ch)) {
				int count = map.get(ch);
				map.replace(ch, count);
				count++;
			} else {
				map.put(ch, 1);

			}
		}
		for (Character key : map.keySet()) {
			System.out.println(key + " " + map.get(key));
		}
	}
}