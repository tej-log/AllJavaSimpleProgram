package com.nt.test;

import java.util.Scanner;

public class countVowelandconsant {
	public static void main(String[] args) {

		String str = "tejsdatekdued";
		// createing varible int
		int vowelcount = 0;
		int consantcount = 0;
		// iterate the loop
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == 'a' || ch == 'o' || ch == 'e' || ch == 'i' || ch == 'u') {
				vowelcount++;
			} else if (ch >= 'a' && ch <= 'z') {
				consantcount++;
			}
		}
		System.out.println("vowel count is::" + vowelcount);
		System.out.println("consanat count is::" + consantcount);
	}
}