package com.nt.test1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExcptionHandlingExample {
	// java 8
	public static void main(String args[]) {
		List<String> list = Arrays.asList("3", "22", "4");
		list.forEach(s -> {
			try {
				System.out.println(Integer.parseInt(s));
			} catch (Exception e) {
				System.out.println("Excepton:" + e.getMessage());
			}
		});
		// List<Integer>inlist
		// =list.stream().map(Integer::parseInt).collect(Collectors.toList());
		// System.out.println(inlist);
	}

}
