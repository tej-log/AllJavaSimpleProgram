package com.nt.tejsa;

public class ClassNotFoundException1 {
	public static void main(String[] args) {
		try {
			Class<?> clazz = Class.forName("com.exmple.NonExictingClass");
			// classNotFoundException
			System.out.println(clazz);
		} catch (ClassNotFoundException e) {
			System.out.println("ClassNotFoundException cought!!" + e.getMessage());
		}
	}

}
