package com.nt.test;

public class RemovetheStringnumber {
	public static String removealldigit(String str) {
		String result = " ";
		// travrese the string from start to end
		for (int i = 0; i < str.length(); i++) {
			// check the specified char is not digit
			// and add this char int result variable
			if (!Character.isDigit(str.charAt(i))) {
				result = result + str.charAt(i);
			}
		}
		return result;
	}

	public static void main(String[] args) {
		String str = "tekskdk33002";
		System.out.println(removealldigit(str));
	}

}
