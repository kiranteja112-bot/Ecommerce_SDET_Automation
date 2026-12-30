package utilities;


import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseClass;
public class ScreenshotListener implements ITestListener { 
	@Override
	public void onTestFailure(ITestResult result) {

	    BaseClass base = (BaseClass) result.getInstance();

	    ScreenshotUtil.captureScreenshot(
	        base.driver,
	        result.getName()
	    );
	}

}
