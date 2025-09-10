package api.utilities;

import org.testng.annotations.DataProvider;
import java.io.IOException;

public class DataProviders {

    String path = System.getProperty("user.dir") + "//test-data//UserData.xlsx";

    // Returns all data from Excel as Object[][]
    @DataProvider(name = "Data")
    public Object[][] getAllData() throws IOException {
        XLUtility xl = new XLUtility(path);

        int rowCount = xl.getRowCount("Sheet1");
        int colCount = xl.getCellCount("Sheet1", 1);

        Object apiData[][] = new Object[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {   // skipping header row
            for (int j = 0; j < colCount; j++) {
                apiData[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }
        return apiData;
    }

    // Returns only usernames (as Object[][] with 1 column)
//    @DataProvider(name = "UserNames")
//    public Object[][] getUserNames() throws IOException {
//        XLUtility xl = new XLUtility(path);
//
//        int rowCount = xl.getRowCount("Sheet1");
//
//        Object userNames[][] = new Object[rowCount][1]; // 1 column only
//
//        for (int i = 1; i <= rowCount; i++) {   // skipping header row
//            userNames[i - 1][0] = xl.getCellData("Sheet1", i, 0);  // column 0 = usernames
//        }
//        return userNames;
//    }
}
