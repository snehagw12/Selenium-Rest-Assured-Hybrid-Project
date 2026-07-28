package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.hybrid.automationpackage.base.BaseTestUI;
import com.hybrid.automationpackage.utils.ExtentManager;
import com.hybrid.automationpackage.utils.ScreenshotUtil;

public class ExtentListener implements ITestListener {

	private static ExtentReports extent = ExtentManager.getExtentReport();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static ThreadLocal<ExtentReports> currentExtent = new ThreadLocal<>();

	public static ExtentTest getTest() {
		return test.get();
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		currentExtent.set(extent);

		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		Object testInstance = result.getInstance();

	    if (testInstance instanceof BaseTestUI uiTest) {
	        WebDriver driver = uiTest.getDriver();
	        String screenshotName = result.getMethod().getMethodName();

	        ScreenshotUtil.captureScreenshot(driver, screenshotName);

	        test.get().log(Status.FAIL, "Test Failed");
	        test.get().log(Status.FAIL, result.getThrowable());

	        String screenshotPath = System.getProperty("user.dir") + "/test-output/screenshots/" + screenshotName + ".png";
	        test.get().addScreenCaptureFromPath(screenshotPath);
	    } else {
	        // For non-UI tests like API tests
	        test.get().log(Status.FAIL, "Test Failed (non-UI test)");
	        test.get().log(Status.FAIL, result.getThrowable());
	    }
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().log(Status.SKIP, "Test Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		if (extent != null)
			extent.flush();
	}
}
