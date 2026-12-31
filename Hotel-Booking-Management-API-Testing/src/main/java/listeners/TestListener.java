
package listeners;

import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import reports.ExtentReportManager;

public class TestListener implements ITestListener {

    public static ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = ExtentReportManager.getReportObject()
                .createTest(result.getMethod().getMethodName());

        extentTest.set(test);

        extentTest.get().info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().pass("Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail("Test Failed");

        extentTest.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.getReportObject().flush();
    }
}
