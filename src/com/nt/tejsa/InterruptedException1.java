package com.nt.tejsa;

public class InterruptedException1 {
	public static void main(String[] args) {
		try {
			System.out.println("sleeping for 2 secounds.....");
			Thread.sleep(2000);
			System.out.println("Awakup");
		} catch (InterruptedException e) {
			System.out.println("Trhead was interrupted::" + e.getMessage());
		}
	}

}
