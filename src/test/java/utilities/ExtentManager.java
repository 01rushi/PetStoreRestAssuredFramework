package utilities;

import java.io.File;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports createInstance(String folderPath) {
        // 1. Generate Timestamp
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String reportName = "Test-Report-" + timeStamp + ".html";

        // 2. Ensure the directory exists
        File directory = new File(folderPath);
        if (!directory.exists()) {
            directory.mkdirs(); // Creates the folder if it doesn't exist
        }

        // 3. Combine folder path and file name
        String fullPath = folderPath + File.separator + reportName;

        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fullPath);

        // Configuration
        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.config().setDocumentTitle("API Automation Report");
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setReportName("User Model API Test Results");

        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);

        // System Info
        extent.setSystemInfo("Automation Engineer", "YourName");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", System.getProperty("os.name"));

        return extent;
    }
}
