
package com.sdet.apiUtils;

import java.util.List;
import org.testng.annotations.DataProvider;

public class APIDataProvider {

    // POSITIVE DATA
    @DataProvider(name = "userIds")
    public Object[][] getUserIds() {

        return loadTestData("src/test/resources/api-testdata.csv");
    }

    // NEGATIVE DATA
    @DataProvider(name = "negativeUserIds")
    public Object[][] getNegativeUserIds() {

        return loadTestData("src/test/resources/api-negative-testdata.csv");
    }

    // REUSABLE CSV DATA LOADER
    private Object[][] loadTestData(String filePath) {

        List<String[]> data = APICSVReader.readCSV(filePath);

        Object[][] testData = new Object[data.size()][4];

        for (int i = 0; i < data.size(); i++) {

            testData[i][0] = Integer.parseInt(data.get(i)[0].trim());
            testData[i][1] = Integer.parseInt(data.get(i)[1].trim());
            testData[i][2] = data.get(i)[2].trim();
            testData[i][3] = data.get(i)[3].trim();
        }

        return testData;
    }
}
