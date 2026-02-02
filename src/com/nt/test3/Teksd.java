package com.nt.test3;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Teksd {
	static int longestpalindromestart=0;
	static int maxlength=0;
	static String LongestPalindrome(String s) {
		for(int i=0;i<s.length();i++) {
			palindrome(s,i,i);
			palindrome(s,i,i+1);
		}
		return s.substring(longestpalindromestart,longestpalindromestart+maxlength);
		
	}
	static void palindrome(String s,int start,int end) {
		while(start>=0&& end<s.length()&& s.charAt(start)==s.charAt(end)){
			start--;
			end++;
		}
		if(maxlength<(end-1)-(start+1)+1) {
			longestpalindromestart=start+1;
			maxlength=(end-start-1);
		}
		//System.out.println(longestpalindromestart);
	}
	public static void main(String[] args) {
		
		String str ="google";
		LongestPalindrome(str);
		//System.out.println(LogestPalindrome(str));
	}
}