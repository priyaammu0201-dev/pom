package utilities;

import java.io.IOException;

public class DataProvider {
    @org.testng.annotations.DataProvider(name = "LoginPage")
    public String[][] getData() throws IOException {
        String path = "C:\\Users\\T. prakash Rao\\OneDrive\\Documents\\Selenium framework\\pom\\testData\\TestData.xlsx";
        ExcelUtility utility = new ExcelUtility(path);

        int noofrows = utility.getRowCount("sheet1");
        int noofcol = utility.getCellCount("sheet1", 1);

        String[][] loginData = new String[noofrows][noofcol];

        // Include the last data row; row 0 contains headers.
        for (int i = 1; i <= noofrows; i++) {
            for (int j = 0; j < noofcol; j++) {
                loginData[i - 1][j] = utility.getCellData("sheet1", i, j);
            }
        }

        return loginData;
    }
}