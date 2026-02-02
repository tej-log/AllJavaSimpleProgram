package com.practice.Program;

import java.util.Arrays;

public class printElements {
	public static void main(String[] args) {
		String[] arr= {"one","two","three","four","five"};
		Arrays.asList(arr).forEach(s->System.out.println(s));
	}

}
