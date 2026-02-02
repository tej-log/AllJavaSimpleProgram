package com.nt.test3;

import java.util.HashSet;

public class longestPalindrome {
	static String res;
	static int Maxlength;

	public static void isPalindrome(String s, int left, int right) {
		while (left >= 0 && right <= s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}
		if (right - left - 1 >= Maxlength) {
			res = s.substring(left + 1, right);
			Maxlength = right - left - 1;
		}
		return;
	}

	public static int LongestPalindrome(String str) {
		res = "";
		Maxlength = 1;
		for (int i = 0; i < str.length(); i++) {
			isPalindrome(str, i, i);
			isPalindrome(str, i, i + 1);
		}
		System.out.println(res);
		return Maxlength;
	}

	public static void main(String[] args) {
		String str = "googletdddd";
		System.out.println(LongestPalindrome(str));
	}
}
//	static int maxlength;
//	static String res;
//
//	static void isPalindrome(String s, int left, int right) {
//		while (left >= 0 && right <= s.length() && s.charAt(left) == s.charAt(right)) {
//			left--;
//			right++;
//		}
//		if (right - left - 1 >= maxlength) {
//			res = s.substring(left + 1, right);
//			maxlength = right - left - 1;
//		}
//		return;
//	}
//
//	static int Palindrome(String str) {
//		res = "";
//		maxlength = 1;
//		for (int i = 0; i < str.length(); i++) {
//			isPalindrome(str, i, i);
//			isPalindrome(str, i, i + 1);
//		}
//		System.out.println(res);
//		return maxlength;
//	}
//
//	public static void main(String[] args) {
//		String str = "google";
//		System.out.println("max length:" + Palindrome(str));
//	}
//}