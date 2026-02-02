package com.nt.test;

import java.util.Scanner;

public class NaturalNumber {
	// write a java program print the natural number
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the natural number");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			System.out.println(i + "");
		}
	}
}
