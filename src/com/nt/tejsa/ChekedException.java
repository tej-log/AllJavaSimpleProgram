package com.nt.tejsa;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChekedException {
	/*
	 * FileNotFoundException ClassNotFoundExcpetion SQLException IOException
	 * InterruptedException
	 */
	public static void main(String[] args) {
		handleFileException();
		handleParseException();
	}

	private static void handleFileException() {
		try {
			FileReader reader = new FileReader("non_excting_file.text");
			reader.read();
			reader.close();

		} catch (FileNotFoundException e) {
			System.out.println("FilenotExcepton Cought!!" + e.getMessage());
		} catch (IOException e) {
			System.out.println("IoException cought reading file!!" + e.getMessage());
		}
	}

	private static void handleParseException() {
		try {

			String dateStr = "2024-04-25";
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date date = sdf.parse(dateStr);
			System.out.println("parse date:" + date);

		} catch (ParseException e) {
			System.out.println("parseExeption caught!!" + e.getMessage());
		}
	}
}
