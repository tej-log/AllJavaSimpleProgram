package com.practice.Program;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		String reverse = " ";
		System.out.println("Enter the strings::");
		Scanner sc = new Scanner(System.in);
		String original = sc.nextLine();
		for (int i = original.length() - 1; i >= 0; i--) {
			reverse = reverse + original.charAt(i);
		}
		if (original.equals(reverse)) {
			System.out.println("given string is palindrome::");
		} else {
			System.out.println("given string is not palindrome::");
		}

	}
}