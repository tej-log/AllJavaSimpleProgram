package com.practice.Program;

import java.util.HashSet;

public class missingnumber {
	public static void main(String args[]) {
		int a[] = {3,4,5,6,7,8,1};
		missingnumber(a);
	}
	public static void missingnumber(int[] a) {
		HashSet<Integer>set =new HashSet<Integer>();
		for(int num:a) {
			set.add(num);
		}
		int n=a.length+1;
		for(int i=0;i<n;i++) {
			if(!set.contains(i)) {
				System.out.println(i-1);
			}
			
		
			
		}
		
	}
}
//	public static void main(String[] args) {
//		// {2,4,5,6,7,8}'
//
//		Integer a[] = { 3, 4, 5, 6, 7 };
//		missingnumber(a);
//	}
//
//	public static void missingnumber(Integer[] a) {
//		// create a hashset
//		HashSet<Integer> set = new HashSet<Integer>();
//		for (int num : a) {
//			set.add(num);
//		}
//		int n = a.length + 1;
//		for (int i = 0; i < n; i++) {
//			if (!set.contains(i)) {
//				System.out.println(i);
//			}
//		}
//	}
//
//}
