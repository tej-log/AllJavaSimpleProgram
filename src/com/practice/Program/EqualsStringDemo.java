package com.practice.Program;

public class EqualsStringDemo {

	public static void main(String[] args) {
		String str1 = new String("Tejas");
		
		String str2 =new String("Tejas");
		//System.out.println(str1.equals(str2));
		//System.out.println(str1.equalsIgnoreCase(str2));
		//System.out.println(str1.compareTo(str2));
		System.out.println(str1.compareToIgnoreCase(str2));
	}
}
