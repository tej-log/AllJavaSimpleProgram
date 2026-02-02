package com.practice.Program;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {

		// take 2 string
		String str1 = "Tejas";
		String str2 = "sajeT";
		System.out.println("Both string are anagra:" + anagramcheck(str1, str2));

	}

	public static boolean anagramcheck(String str1, String str2) {
		char ch1[] = str1.toCharArray();
		char ch2[] = str2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);

		return Arrays.equals(ch1, ch2);
	}

}
