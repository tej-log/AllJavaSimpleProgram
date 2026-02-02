package com.nt.test;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class EvanandOdd {
	
	public static void main(String args[]) {
		int number[]= {33,33,22,55,5,22,6};
		System.out.println("enter the even number present in the arrays");
		for(int i=0;i<number.length;i++) {
			if(number[i]% 2==0) {
				System.out.println(number[i]+" ");
			}
		}
	}
}
//		int number[] = { 33, 5, 22, 55, 22, 5, 77, 2 };
//		System.out.println("print the even number present in the array");
//		for (int i = 0; i < number.length; i++) {
//			if (number[i] % 2 == 0) {
//				System.out.print(number[i] + " ");
//
////					//print the odd number
////					if(number[i]%2!=0) {
////						System.out.println(number[i]+" ");
//		