package com.sdet.testUtils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class CSVReader {
	
	public static List<String[]> readCSV(String filePath) {

        List<String[]> testData = new ArrayList<>();  //	Stores multiple CSV rows

        try (BufferedReader reader =                                        //Reads the file
                new BufferedReader(new FileReader(filePath))) {

           

            // Skip the header row
            reader.readLine();   //	Reads one row
            
            String line;
            int rowNumber = 1;

            while ((line = reader.readLine()) != null) {
            	
            	 rowNumber++;
            	 
            	 // Skip empty rows
                 if (line.trim().isEmpty()) {
                     continue;
                 }

                 // Split CSV values
                String[] values = line.split(",", -1);      //	Separates columns
                
                // Validate column count
                if (values.length != 3) {
                    throw new IllegalArgumentException(
                        "Invalid column count at row " + rowNumber
                    );
                }
                
                // Validate empty values
                for (String value : values) {

                    if (value.trim().isEmpty()) {
                        throw new IllegalArgumentException(
                            "Missing value at row " + rowNumber
                        );
                    }
                }
                
                
             // Validate scenario name
                if (!values[2].equalsIgnoreCase("validLogin")
                        && !values[2].equalsIgnoreCase("invalidLogin")) {

                    throw new IllegalArgumentException(
                        "Invalid scenario at row " + rowNumber
                    );
                }

                // Add valid data
                testData.add(values);   //	Stores each row
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to read CSV file", e
            );
        }
        
        if (testData.isEmpty()) {
            throw new IllegalArgumentException(
                "CSV file contains no test data"
            );
        }

        return testData;
    }

}
