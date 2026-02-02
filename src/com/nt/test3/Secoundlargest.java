package com.nt.test3;

import java.util.Arrays;

public class Secoundlargest {
	public static void main(String[] args) {
		int arr[] = { 33, 44, 22, 5, 2, 55, 6, 55 };
		int num = arr.length;
		// declare index
		int highest = Integer.MIN_VALUE;
		int secound = Integer.MIN_VALUE;
		// traveser the value
		for (int i = 0; i < num; i++) {
			// if comprae
			if (arr[i] > highest) {
				secound = highest;
				highest = arr[i];
			}
			if (arr[i] < highest && arr[i] > secound) {
				secound = arr[i];
			}
		}
		System.out.println("secound largest number:" + secound);
//	 int num=arr.length;
//	 Arrays.sort(arr);
//	 System.out.println("secound largest number::"+arr[num-2]);
	}

}
