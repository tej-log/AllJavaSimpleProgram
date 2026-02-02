package com.nt.test;

import java.util.Scanner;

public class Naturalnumsum {
	public static void main(String args[]) {
		int n, sum = 0;
		System.out.println("enter the number of team");
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			sum = sum + i;
		}
		System.out.println("addtion:" + sum);
	}
}
