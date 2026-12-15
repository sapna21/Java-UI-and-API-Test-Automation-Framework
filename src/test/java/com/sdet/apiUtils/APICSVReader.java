package com.sdet.apiUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;

public class APICSVReader {

    public static List<String[]> readCSV(String filePath) {

        List<String[]> testData = new ArrayList<>();

        try (BufferedReader reader =
        		new BufferedReader(
        			    new InputStreamReader(
        			        new FileInputStream(filePath),
        			        StandardCharsets.UTF_8
        			    )
        			)) {

        	
        	String header = reader.readLine();

        	if (header == null) {
        	    throw new IllegalArgumentException(
        	            "Missing CSV header in file: " + filePath);
        	}

        	header = header.replace("\uFEFF", "")
                    .replace("ï»¿", "")
                    .trim()
                    .replaceAll("\\s*,\\s*", ",");

        	if (!header.equalsIgnoreCase(
        	        "userId,expectedStatusCode,expectedName,expectedEmail")) {
        	    throw new IllegalArgumentException(
        	            "Invalid CSV header in file: " + filePath
        	            + ". Found: " + header);
        	}

        	   // Read CSV rows
            String line;
            int rowNumber = 1;

            while ((line = reader.readLine()) != null) {

                rowNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",", -1);
				/*
				 * System.out.println("CSV Row " + rowNumber + ": " +
				 * java.util.Arrays.toString(values));
				 */
                if (values.length != 4) {
                    throw new IllegalArgumentException(
                            "Invalid column count at row " + rowNumber);
                }

             // Validate numeric values
                int statusCode;

                try {
                    Integer.parseInt(values[0].trim());
                    statusCode = Integer.parseInt(values[1].trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Invalid numeric value at row " + rowNumber);
                }

                // Validate successful response test data
                if (statusCode == 200) {

                    if (values[2].trim().isEmpty()
                            || values[3].trim().isEmpty()) {
                        throw new IllegalArgumentException(
                                "Expected name or email is missing at row " + rowNumber);
                    }

                    if (!values[3].trim().contains("@")) {
                        throw new IllegalArgumentException(
                                "Invalid email at row " + rowNumber);
                    }
                }

                testData.add(values);
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to read API CSV file: " + filePath, e);
        }

        if (testData.isEmpty()) {
            throw new IllegalArgumentException(
                    "API CSV file contains no test data");
        }

        return testData;
    }
}