package com.nt.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class totalnumbercharcater {
public static void main(String[] args) {
		String str ="tejavasnat";
		ArrayList<Character>list = new ArrayList<Character>();
		for(int i=0;i<str.length();i++) {
			list.add(str.charAt(i));
		}
		HashMap<Character,Integer>map = new HashMap<>();
		for(int i=0;i<str.length();i++) {
			map.putIfAbsent(list.get(i), Collections.frequency(list,list.get(i)));
			
		}
		for(Map.Entry<Character, Integer>e:map.entrySet()) {
			System.out.println("Character is:"+e.getKey()+" "+e.getValue());
		}
}
}