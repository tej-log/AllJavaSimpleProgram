package com.practice.Program;

import java.util.stream.IntStream;

public class PrintAlternativeNumbers {
	public static void main(String[] args) {
		int arrays[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		IntStream.range(0, arrays.length).filter(i -> i % 2 == 0).map(i -> arrays[i]).forEach(System.out::println);
	
	}

}
