	package com.nt.test;

public class Swapfirstandlast {
	public static void main(String[] args) {
		String str = "tejas";
		System.out.println(swapfirstandlast(str));

	}

	public static String swapfirstandlast(String str) {

		if (str.length() < 2)
			return str;
		StringBuilder sb = new StringBuilder(str);
		char first = sb.charAt(0);
		sb.setCharAt(0, sb.charAt(sb.length() - 1));
		sb.setCharAt(sb.length() - 1, first);
		return sb.toString();
	}
}