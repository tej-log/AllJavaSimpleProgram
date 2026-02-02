package com.nt.test;

public class Middle {
	// write a java program print the middle character in string
	public static void middleCharacter(String str) {
		int len = str.length();
		int middle = len / 2;
		System.out.println(str.charAt(middle));
	}

	public static void main(String[] args) {
		String str = "tejas";
		middleCharacter(str);
	}
}