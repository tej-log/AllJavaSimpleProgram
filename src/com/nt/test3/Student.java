package com.nt.test3;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class Student {
	public static void main(String[] args) {
		String str ="tejsdjs";
		int vowelcount =0;
		int consatncount =0;
		
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(ch=='a'||ch=='i'||ch=='e'||ch=='o'||ch=='u') {
			vowelcount++;
			
		}else {
			if(ch >'a' && ch <'z') {
				consatncount++;
			}
				
			}
		
		}
	System.out.println("vowelcount::"+vowelcount);
	System.out.println("consant count::"+consatncount);
	}
	}
		