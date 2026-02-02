package com.nt.test2;

import java.util.HashMap;
import java.util.Map;

public class Countcharacter {
	public static void main(String[] args) {
		try {
			String str = "tejaspati";
			counteachCharacter(str);
		} catch (InvalideStringException e) {
			System.out.println("cought exception!!" + e.getMessage());
		}
	}

	private static void counteachCharacter(String str) throws InvalideStringException {
		if (str == null || str.isEmpty()) {
			throw new InvalideStringException("Input string is null of empty!!");
		}
		Map<Character, Integer> map = new HashMap<>();
		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
			// TODO Auto-generated method stub

		}
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

	}
}
