package com.nt.tejsa;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test3 {

	
		public static void main(String[] args) {
			
		        List<String> list = Arrays.asList("AA", "BB", "AA", "CC");
		  Map<String,Long>duplicate=    list.stream().distinct().
				  collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		      System.out.println(duplicate);
		}
}
//		  Map<String,Long>duplicates=  list.stream().collect(Collectors.(s->s,Collectors.counting()))
//		        .entrySet.stream()
//		        .filter(entry->entry.getValue()>1)
//		        .Count();
//		        System.out.println(duplicates);
//		}
//		}
//
//
