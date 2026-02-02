package com.practice.Program;

import java.util.HashMap;
import java.util.Map;

public class Duplicatedoenot {

	public static void main(String args[]) {
		int number[] = { 33, 44, 22, 55, 56, 22, 6 };
	//secound largest number
		int firstnumber =Integer.MIN_VALUE;
		int secoundnumber =Integer.MIN_VALUE;
		
		for(int num:number) {
			if(num>firstnumber) {
				firstnumber=secoundnumber;
				secoundnumber=num;
			}else if(num>secoundnumber && num!=firstnumber) {
				secoundnumber=firstnumber;
			}
		}
		System.out.println("secound lrgest number is::"+secoundnumber);
	}
}