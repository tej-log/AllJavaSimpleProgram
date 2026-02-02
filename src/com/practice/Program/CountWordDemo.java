package com.practice.Program;

import java.util.Scanner;

public class CountWordDemo {
	// fibbonif series
	public static void main(String args[]) {
		int n = 10;
		int firstnubmer = 0;
		int secoundnuber = 1;
		System.out.println("fibbbonic serriesc:" + n + "terms");
		for (int i = 0; i <= n; i++) {
			System.out.println(firstnubmer + " ");
			int nextelemetns = firstnubmer + secoundnuber;
			secoundnuber = firstnubmer;
			firstnubmer = nextelemetns;
		}
	}
//	public static void main(String args[]) {
//		int n = 10;
//		int firstnumber = 0;
//		int secoundnumber = 1;
//		System.out.println("fibbonic serice untill:" + n + "terms");
//		for (int i = 0; i < n; i++) {
//			System.out.println(firstnumber + " ");
//			int nextterm = firstnumber + secoundnumber;
//			secoundnumber = firstnumber;
//			firstnumber = nextterm;
//		}
//	}
}