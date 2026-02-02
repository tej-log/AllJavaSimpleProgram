package com.practice.Program;

import java.util.HashSet;
import java.util.Set;

public class Removeduplicate {
	public static void main(String args[]) {
		String str = "Tejte";
		System.out.println(removeduplicate(str));

	}

	private static String removeduplicate(String str) {
		// TODO Auto-generated method stub
		Set<Character> set = new HashSet<Character>();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!set.contains(ch)) {
				set.add(ch);
				sb.append(ch);
			}
		}
		return sb.toString();
	}
}
