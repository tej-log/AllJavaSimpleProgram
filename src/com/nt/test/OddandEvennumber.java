package com.nt.test;

import java.util.Scanner;

public class OddandEvennumber {
	public static void main(String[] args) {
		int n, i, sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number ");
		n = sc.nextInt();
		if (n % 2 == 0) {
			for (i = 0; i <= n; i = i ++) {
				sum = sum + i;
			}
			System.out.println("Sum of even number " + sum);
		} else {
			for (i = 1; i <= n; i++) {
				sum = sum + i;
			}
			System.out.println("Sum of odd number " + sum);
		}
	}

}
