package com.nt.test1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class StreamForEach {
	private static char[] t;

	public static void main(String args[]) {
	List<String>list = new ArrayList<>();
	list.add("tejas");
	list.add("rajes");
	list.add("rames");
	list.add("reaju");
	list.add("eks");
	
	for(String s:list) {
		if(s.startsWith("r")) {
			System.out.println(s);
		}
		
	}
	list.stream().filter(t->t.startsWith("t")).forEach(t->System.out.println(t));
	for(String s:list) {
		System.out.println(s);
	}
	list.stream().forEach(t->System.out.println(t));
	Map<Integer,String>map   = new HashMap();
	map.put(1, "a");
	map.put(2, "b");
	map.put(3, "c");
	map.forEach((key,value)->System.out.println(key+":"+value));
	map.entrySet().stream().forEach(obj->System.out.println(obj));
	
	Consumer<String>consume=(t)->System.out.println(t);
	for(String s1:list) {
		consume.accept(s1);
		
	}
	}
}
