package com.nt.tejsa;

import java.util.HashMap;
import java.util.Map;

class InvalidStringException extends Exception {
	public InvalidStringException(String message) {
		super(message);
	}
}

public class Characterfrequencyusingtryandcatch {

	public static void main(String[] args) {
		try {
			String str = "tjtesskdkd";
			counteachCharacter(str);
		} catch (InvalidNumberException e) {
			System.out.println("exception cought::" + e.getMessage());
		}
	}

	private static void counteachCharacter(String str) throws InvalidNumberException {
		if (str == null || str.isEmpty()) {
			throw new InvalidNumberException("input string is null or empty!!");
		}
		Map<Character, Integer> map = new HashMap<>();

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

	}

}
