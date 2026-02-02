package com.nt.tejsa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MapandReduceExample {
	public static void main(String args[]) {
		List<Integer> list = Arrays.asList(3, 4, 2, 5, 2);

		// find the Longest string
		List<String> words = Arrays.asList("tejas", "tej", "Tejaspat");
		int sum = 0;
		for (int n : list) {
			sum = sum + n;
		}
		System.out.println(sum);
		int sum1 = list.stream().mapToInt(i -> i).sum();
		System.out.println(sum1);

		Integer reducesum = list.stream().reduce(0, (a, b) -> a + b);
		System.out.println(reducesum);

		Optional<Integer> sum13 = list.stream().reduce(Integer::sum);
		System.out.println(sum13);
		Integer max = list.stream().reduce(Integer::max).get();
		System.out.println("maximum valeus:" + max);
		String LongestString = words.stream().reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2)
				.get();
		System.out.println("longest string::" + LongestString);
	}

}
