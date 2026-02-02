package com.nt.test3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class NonrepeatCharacter {
	public static void main(String[] args) {
		// String str ="aabbccdef";
		char ch = getFirstNonRepeatCharacter("aabbccdef");
		System.out.println("Non repeatCharacter::" + ch);
	}

	private static char getFirstNonRepeatCharacter(String str) {
		// TODO Auto-generated method stub
		Map<Character, Integer> map = new LinkedHashMap<>();
		for (char c : str.toCharArray()) {
			map.put(c, map.containsKey(c) ? map.get(c) + 1 : 1);
		}
		for (Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 1) {
				return entry.getKey();
			}
		}
		throw new RuntimeException("did't find any non repeact character:");
	}

}
