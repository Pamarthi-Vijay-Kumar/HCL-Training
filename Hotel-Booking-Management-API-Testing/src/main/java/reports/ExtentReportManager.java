
package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;

    public static ExtentReports getReportObject() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter("Reports/ExtentReport.html");

            spark.config().setDocumentTitle("Automation Testing Report");
            spark.config().setReportName("Selenium Test Execution Report");
            spark.config().setTheme(
                    com.aventstack.extentreports.reporter.configuration.Theme.DARK
            );

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Vijay");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Automation Tool", "Selenium");
            extent.setSystemInfo("Framework", "TestNG");
        }

        return extent;
    }
}