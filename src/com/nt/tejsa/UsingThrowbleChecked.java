package com.nt.tejsa;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class UsingThrowbleChecked {
	public static void main(String[] args) {
		try {
			reaFile();

		} catch (IOException e) {
			System.out.println("cought exception in main:" + e.getMessage());
		}
	}

	public static void reaFile() throws IOException {
		FileReader fr = new FileReader("missing file.text");
		BufferedReader br = new BufferedReader(fr);
		System.out.println(br.readLine());
		br.close();

	}

	private static void FileReader(String string) {
		// TODO Auto-generated method stub

	}

}
