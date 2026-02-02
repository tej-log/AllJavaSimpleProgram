package com.nt.test3;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class secound {
	public static void main(String[] args) {
	   List<Integer>list = Arrays.asList(33,55,22,55,6,7,77,88);
	   List<Integer>even=list.stream().filter(e->e%2==0).collect(Collectors.toList());
	   System.out.println("even number is::"+even);
	   System.out.println("_________________________________________");
	   List<Integer>odd =list.stream().filter(e->e%2!=0).collect(Collectors.toList());
	   System.out.println("even umber is::"+odd);
	   System.out.println("________________________________________");
	   Integer max =list.stream().max(Comparator.comparing(Integer::valueOf)).get();
	   System.out.println("maximun number is::"+max);
	   System.out.println("_______________________________________");
	   Integer min =list.stream().min(Comparator.comparing(Integer::valueOf)).get();
	   System.out.println("minum number is:"+min);
	   System.out.println("__________________________________");
	    list.stream().sorted().forEach(System.out::println);
	    //remove the duplicate number
	    List<Integer>duplicate =list.stream().distinct().collect(Collectors.toList());
	    System.out.println("remove the duplicate number::"+duplicate);
	    System.out.println("_______________________________________");
	    //print the duplccate number	
	    Set<Integer>dup =list.stream().filter(e->Collections.frequency(list, e)>1).collect(Collectors.toSet());
	    System.out.println("print the duplicate number ::"+dup);
	    System.out.println("______________________________");
	    //secound largest number
//	    List<Integer>secound =
//	    		list.stream()
//	    		.distinct()
//	    		.skip(1)
//	    		.limit(1)
//	    		.toList();
//	    System.out.println(secound);
//	   //syso
	}
}