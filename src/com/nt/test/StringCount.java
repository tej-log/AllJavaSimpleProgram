package com.nt.test;

import java.util.HashMap;

public class StringCount {
	public static void main(String args[]) {
		//write a java program print the character in a String
		String str = "d3k3g3";
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (Character.isAlphabetic(str.charAt(i))) {
				System.out.println(str.charAt(i));
			} else {
				int x = Character.getNumericValue(str.charAt(i));
				for (int j = 1; j < x; j++) {
					System.out.println(str.charAt(i - 1));
				}
			}
		}
	}
}
//		String str ="teeks";
//		HashMap<Character,Integer>map = new HashMap<Character,Integer>();
//		for(int i=0;i<str.length();i++) {
//		char ch=	str.charAt(i);
//		if(map.containsKey(ch)) {
//		int count=map.get(ch);
//		count++;
//		map.replace(ch, count);
//		}else {
//			map.put(ch, 1);
//		}
//	}
//		for(Character:map
//	}
////		String str ="tejas";
////		Map<Character,Integer>map = new LinkedHashMap<>();
////		for(int i=0;i<str.length();i++) {
////			char ch=str.charAt(i);
////			if(map.get(str.charAt(i))!=null) {
////				map.put(str.charAt(i), map.get(str.charAt(i))+1);
////			}else {
////				map.put(str.charAt(i), 1);
////			}
////		}
////		StringBuffer sb = new StringBuffer();
////		for(Entry<Character,Integer>entry:map.entrySet()) {
////			sb.append(entry.getKey());
////			sb.append(entry.getValue());
////			
////		}
////		System.out.println(sb.toString());
////			
//		}
//	}
////		int[] arr = new int[] {1,2,4,5,6};
////		System.out.println("2nd largest number=="+secound(arr,5));
////	}
////
////	private static int secound(int[] arr, int total) {
////		// TODO Auto-generated method stub
////		int temp=0;
////		for(int i=0;i<arr.length;i++) {
////			for(int j=i+1;j<arr.length;j++) {
////				if(arr[i]>arr[j]) {
////					
////					temp=arr[i];
////					arr[i]=arr[j];
////					arr[j]=temp;
////				}
////			}
////		}
////		return arr[total-3];
////	}
////	}
//////		int arr[]= {1,2,4,5};
//////		int sum=0;
//////		for(int i=0;i<arr.length;i++) {
//////			sum=sum+arr[i];
//////			
//////		}
//////		System.out.println(sum);
//////		int sum1=0;
//////		for(int j=1;j<=5;j++) {
//////			sum1=sum1+j;
//////		}
//////		System.out.println(sum1);
////		System.out.println("missing number is=="+(sum1-sum));
////	}
////}
////		
////////			System.out.println(arr[i]);
//////				}
//////			}
//////		}
//////	}
//////}
//////for(int i=0;i<arr.length;i++) {
//////			for(int j=i+1;j<arr.length;j++) {
//////				if(arr[i]==arr[j]) {
//////				/=0;i<name.length();i++) {