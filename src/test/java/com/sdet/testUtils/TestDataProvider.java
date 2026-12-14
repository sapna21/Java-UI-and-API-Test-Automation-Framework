package com.sdet.testUtils;

import java.util.List;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
	
	 @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {

	        List<String[]> data =
	                CSVReader.readCSV(
	                    "src/test/resources/testdata.csv"
	                );

	        Object[][] testData = new Object[data.size()][3];

	        for (int i = 0; i < data.size(); i++) {

	        	testData[i][0] = data.get(i)[0]; // username
	            testData[i][1] = data.get(i)[1]; // password
	            testData[i][2] = data.get(i)[2]; // scenario
	        }

	        return testData;
	    }

}
