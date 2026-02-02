package com.nt.tejsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UnchekecExampleMultiples {

	public static void main(String[] args) {
		handleNullPinter();
		handleArithmatic();
		handleArrauIndex();
		handlenumberFormat();

	}

	private static void handlenumberFormat() {
		try {
			String value = "abd332";
			int num = Integer.parseInt(value);
			// System.out.println(num);
		} catch (NumberFormatException e) {
			System.out.println("number formatExceptin:" + e.getMessage());
		}
	}

	private static void handleArrauIndex() {
		try {
			int arr[] = { 3, 4, 2 };
			System.out.println(arr[3]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("ArraysIndexOutBundExcpetion cought!!" + e.getMessage());
		}
	}

	private static void handleArithmatic() {
		try {

			int a = 5 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Arithmatic exaption:" + e.getMessage());

		}
	}

	private static void handleNullPinter() {
		// TODO Auto-generated method stub
		try {
			String test = null;
			System.out.println("length:" + test.length());

		} catch (NullPointerException e) {
			System.out.println("null pointer exeption:" + e.getMessage());
		}
	}
}