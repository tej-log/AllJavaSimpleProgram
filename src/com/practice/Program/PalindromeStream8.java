package com.practice.Program;

import java.util.Scanner;
import java.util.stream.IntStream;

public class PalindromeStream8 {
	public static void main(String[] args) {
		// take scannner object
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a numbers:");
		int number = sc.nextInt();
		sc.close();
		if (isPalindrome(number)) {
			System.out.println("numbers is a palindrome:" + number);
		} else {
			System.out.println("number is not a palindrome:" + number);
		}
	}

	public static boolean isPalindrome(int number) {
		String original = String.valueOf(number);
		String rev = IntStream.rangeClosed(1, original.length()).mapToObj(i -> original.charAt(original.length() - i))
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString();
		return original.equals(rev);

	}

}
