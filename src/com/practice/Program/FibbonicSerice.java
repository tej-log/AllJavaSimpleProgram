package com.practice.Program;

public class FibbonicSerice {

	public static void main(String[] args) {
		// 0+1 =1,1+2=3 =0,1,1,2,3,,5
		int n = 10;
		int firstnumber = 0;
		int secoundnumber = 1;
		System.out.println("fibbonic serice till" + n + "terms");
		for (int i = 1; i <= n; i++) {
			System.out.println(firstnumber + " ");
			int nextTerm = firstnumber + secoundnumber;
			firstnumber = secoundnumber;
			secoundnumber = nextTerm;

		}
	}
}
