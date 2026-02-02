package com.nt.test;

public class FirstandLastremove {
	// writer a java program remove the first and last character
	public static void main(String[] args) {
		String str ="tejas";
		System.out.println(firstandlast(str));
	}

	private static String firstandlast(String str) {
	str=str.substring(1,str.length()-1);
		return str;

	}
}