package com.nt.test1;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(33, 44, 2);
		list.stream().forEach(t -> System.out.println("print:" + list));
	}
}
//
//		// assing consumer
////		Consumer<Integer> consumer = t -> System.out.println("prininting :" + t);
////
////		consumer.accept(10);
//		List<Integer>list=Arrays.asList(3,4,2,4,5,2,5);
//		list.stream().forEach(t -> System.out.println("print :" + t));
//
//	}
//}
