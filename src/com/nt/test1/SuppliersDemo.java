package com.nt.test1;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SuppliersDemo {

	public static void main(String[] args) {
		Supplier<String> supplier = () -> "Hi String";
		System.out.println(supplier.get());
		List<String> list = Arrays.asList();
		System.out.println(list.stream().findAny().orElseGet(supplier));
	}
	// Supplier<String> supplier = new SuppliersDemo();
	// System.out.println(supplier.get());
}
