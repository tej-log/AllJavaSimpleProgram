package com.nt.test1;

import java.util.Arrays;
import java.util.List;

public class PredicateDemo {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(34, 4, 2, 4, 5, 2);
		list.stream().filter(t -> t % 2 != 0).forEach(t -> System.out.println("print:" + t));
		// list.stream().filter(null).forEach(t -> System.out.println("print:" + t));
	}
}
//
////	@Override
////	public boolean test(Integer t) {
////		if (t % 2 == 0) {
////			return true;
////		} else {
////			return false;
////		}
////	}
//
//	public static void main(String[] args) {
//		Predicate<Integer> predicate = t ->t%2==0; {
////			if (t % 2 == 0) {
////				return true;
////			} else {
////				return false;
////			}
////		};
//		System.out.println(predicate.test(8));
//		List<Integer>list = Arrays.asList(3,3,2,4,5);
//		list.stream().
//		// Predicate<Integer> predicate = new PredicateDemo();
//		// System.out.println(predicate.test(7));
//	}
//
//}
//}