package com.nt.test;

import java.util.Scanner;

public class PrinttheOddnumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		for (int i = 0; i <= n; i = i + 2) {
			System.out.println(i + " ");
		}

	}
}