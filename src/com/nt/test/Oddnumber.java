package com.nt.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Oddnumber {
	public static void main(String[] args) {
		int number[] = { 33, 33, 22, 55, 55, 77, 88, 99 };
		int smallnumber = 0;
		int largestnumber = 0;

		for (int i = 0; i < number.length; i++) {
			// for(int j=i+1;j<number.length;j++) {
			if (number[i] < largestnumber) {
				largestnumber=number[i];

			} else if (number[i] > smallnumber) {
			}
		}
		System.out.println("given number is::" + Arrays.toString(number));
		System.out.println("smallest number is::" + smallnumber);
		System.out.println("largest number is::" + largestnumber);
	}

}
