package com.usecases.testing.UseCase1.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.usecases.testing.UseCase1.base.TestBase;

public class TestListener implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
        TestBase.test = TestBase.extent.createTest(result.getMethod().getMethodName());
	}

    @Override
    public void onTestSuccess(ITestResult result) {
        TestBase.test.pass("Test Passed");
    }

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
        TestBase.test.fail(result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
        TestBase.test.skip("Test Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		TestBase.extent.flush();
	}

}
