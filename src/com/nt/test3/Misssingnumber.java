package com.nt.test3;

public class Misssingnumber {
	public static void main(String[] args) {

		int number[] = { 2, 3, 5, 1 };
		int sum = 0;
		for (int i = 0; i < number.length; i++) {
			sum = sum + number[0];

		}
		System.out.println(sum);

		int sum1 = 0;
		for (int j = 1; j <= 5; j++) {
			sum1 = sum1 + j;
		}
		System.out.println(sum1);
	}

}
