package com.nt.test1;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class MapandReduce {

	public static void main(String args) {
		int number[] = { 3, 4, 2, 4, 6, 7, 7, 7, 3 };
		// coun tthe nuber in the arrrays
		// System.out.println(number.length);
		// find the secound highet number sin
		int largestnumber = 0;
		int secooundhighest = 0;
		for (int i = 0; i < number.length; i++) {
			if (number[i] > largestnumber) {
				largestnumber = number[i];
				// largestnumber=secooundhighest;
				// secooundhighest=numberi
			} else if (number[i] < secooundhighest) {
				secooundhighest = number[i];
			}
		}
		System.out.println("given number is aarys:" + Arrays.toString(number));
		System.out.println("largest numbers::" + largestnumber);
		System.out.println("secoundlargst numbers is:" + secooundhighest);

	}
}