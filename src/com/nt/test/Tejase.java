package com.nt.test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Tejase {
	public static String removeall(String str) {
		String result =" ";
		for(int i=0;i<str.length();i++) {
			if(!Character.isDigit(str.charAt(i))) {
				result =result+str.charAt(i);
			}
		}
		return result;
	}
	public static void main(String args[]) {
		String str ="tekdkk330";
		System.out.println(removeall(str));
	}
}
//		String result = "";
//		for(int i=0;i<str.length();i++) {
//			if(!Character.isDigit(str.charAt(i))) {
//				result =result+str.charAt(i);
//			}
//		}
//		return result;
//	}
//	public static void main(String args[]) {
//		String str ="teslsmmd829";
//		System.out.println(removeall(str));
//	}
//			
//}