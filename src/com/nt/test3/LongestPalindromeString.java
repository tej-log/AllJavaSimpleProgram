package com.nt.test3;

public class LongestPalindromeString {
	static int maxLength;
	static String res;

	static void SubUtil(String s, int left, int right) {
		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}
		if (right - left - 1 >= maxLength) {
			res = s.substring(left + 1, right);
			maxLength = right - left - 1;
		}
		return;
	}

	static int longestPalindrome(String str) {
		res = " ";
		maxLength = 1;
		for (int i = 0; i < str.length(); i++) {
			SubUtil(str, i, 1);
			SubUtil(str, i, i + 1);

		}
		// System.out.println("Longest palindrome substring is:");
		System.out.println(res);
		return maxLength;
	}

	public static void main(String[] args) {
		String str = "google";
		System.out.println(longestPalindrome(str));
		//System.out.println(str);
	}
}