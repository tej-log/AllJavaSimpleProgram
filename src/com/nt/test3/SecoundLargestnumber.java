package com.nt.test3;

import java.util.Arrays;

public class SecoundLargestnumber {
	public static void main(String[] args) {
		//carete int array inilaxed in array
		int array[]= {33,2,4,1,5,6,7};
		Arrays.sort(array);
		
		System.out.println("firest hiest elemetns in the arays::"+array[array.length-1]);
		System.out.println("secound highest elemetns in the array:"+array[array.length-2]);
	}

}
