package com.nt.test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class countString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the path to the text file: ");
		String filePath = sc.nextLine();

		int wordCount = 0, lineCount = 0, charCount = 0;
		Map<String, Integer> map = new HashMap<>();

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				lineCount++;
				charCount += line.length();

				// Split using regex for word boundaries
				String[] words = line.toLowerCase().split("\\W+");
				for (String word : words) {
					if (!word.isEmpty()) {
						wordCount++;
						map.put(word, map.getOrDefault(word, 0) + 1);
					}
				}
			}

		
			String mostFrequent = null;
			int maxCount = 0;
			for (Map.Entry<String, Integer> entry : map.entrySet()) {
				if (entry.getValue() > maxCount) {
					mostFrequent = entry.getKey();
					maxCount = entry.getValue();
				}
			}

		
			System.out.println("\n--- Analysis Result ---");
			System.out.println("Total lines       : " + lineCount);
			System.out.println("Total words       : " + wordCount);
			System.out.println("Total characters  : " + charCount);
			System.out.println("Most frequent word: " + mostFrequent + " (" + maxCount + " times)");
		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
	}
}
