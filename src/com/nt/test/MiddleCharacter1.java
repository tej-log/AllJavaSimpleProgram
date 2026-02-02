package com.nt.test;

import java.util.Scanner;

public class MiddleCharacter1 {
	public static void middlecharacter(String str) {
	int leng=	str.length();
	int middle =leng/2;
	System.out.println(str.charAt(middle));
	}
	
	
	public static void main(String args[]) {
		String str ="ramesht";
		middlecharacter(str);
	}
}