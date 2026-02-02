package com.nt.test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Tesk {
	
	public static void main(String args[]) {
	
		List<Integer>list= Arrays.asList(44,22,4,55,2,55,6,77,66,77);
		list.stream().filter(e->e%2==0).forEach(System.out::println);
		System.out.println("......................................");
		list.stream().filter(t->t%2!=0).forEach(System.out::println);
	//List<Integer>sort=	list.stream().collect(Collections.reverseOrder()).collect(Collectors.toList());
		//System.out.println(sort);
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		list.stream().sorted().forEach(System.out::println);
		System.out.println("________________________________________");
		list.stream().distinct().collect(Collectors.toList());
		
	}
}