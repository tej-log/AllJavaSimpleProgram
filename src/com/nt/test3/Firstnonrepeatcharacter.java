package com.nt.test3;

import java.util.LinkedList;

public class Firstnonrepeatcharacter {
	public static void main(String args[]) {
		String str = "Tejastej";
		NonreapeatCharacter(str);
	}

	private static void NonreapeatCharacter(String str) {
		LinkedList<Character> list = new LinkedList<Character>();
		list.add(str.charAt(0));
		for (int i = 0; i < str.length(); i++) {
			// if(list.containsAll(str.charAt(i)))
			if (list.contains(str.charAt(i))) {
				list.remove(list.indexOf(str.charAt(i)));
			} else {
				list.add(str.charAt(i));
			}
		}
		System.out.println(list.get(0));

	}
}