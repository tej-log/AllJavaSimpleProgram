package com.practice.Program;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
	   int number[]= {33,44,22,442,4};
	   Map<Integer,Long>result=
			   Arrays.stream(number)
			   .boxed()
			   .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	   System.out.println(result);
			   
	}
}