package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name = "UserData")
    public Object[][] userData() throws IOException {
        ExcelReaders reader = new ExcelReaders("src/test/resources/TestDataExcelFiles/UserTestData.xlsx",
                "UserData");
        return reader.getAllData(); // Reads whole file and returns it
    }
    @DataProvider(name= "UserName")
    public Object [] userName() throws IOException {
        ExcelReaders reader = new ExcelReaders("src/test/resources/TestDataExcelFiles/UserTestData.xlsx",
                "UserData");
        return reader.getSingleColValue(1);
    }
}

