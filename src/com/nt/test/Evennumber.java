package com.nt.test;

import java.util.Scanner;

public class Evennumber {
	public static void main(String[] args) {

		System.out.println("enter the number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		for (int i = 0; i <= n; i = i + 2) {
			System.out.println(i + " ");
		}

	}
}
