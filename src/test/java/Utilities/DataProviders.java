package Utilities;

import org.testng.annotations.DataProvider;



import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {

        String path = System.getProperty("user.dir")
                      + "/testData/mylogintestdata.xlsx";

        Object[][] data =
                ExcelUtility.getExcelData(path, "Sheet1");

        return data;
    }

	}

