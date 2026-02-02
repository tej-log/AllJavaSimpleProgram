package com.nt.tejsa;

class InvalidNumberException extends Exception {
	public InvalidNumberException(String message) {
		super(message);
	}
}

public class EvenOddExampleThrows {
	public static void main(String[] args) {
		try {
			checkEvenOdd(4);
			checkEvenOdd(5);
			checkEvenOdd(-8);
			checkEvenOdd(9);
		} catch (InvalidNumberException e) {
			System.out.println("cought exaption:" + e.getMessage());
		}
	}

	private static void checkEvenOdd(int num) throws InvalidNumberException {
		if (num < 0) {
			throw new InvalidNumberException("negitive number is not allowed..");
		}
		if (num % 2 == 0) {
			System.out.println(num + "is even...");
		} else {
			System.out.println(num + "is odd...");
		}
	}

}
