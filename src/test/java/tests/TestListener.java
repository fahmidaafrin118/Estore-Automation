package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class TestListener extends BaseTest
        implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getName();

        ScreenshotUtil.captureScreenshot(
                driver,
                testName
        );

        try {

            PDFReportUtil.generatePDFReport(
                    testName,
                    "PASS"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getName();

        ScreenshotUtil.captureScreenshot(
                driver,
                testName + "_FAILED"
        );

        try {

            PDFReportUtil.generatePDFReport(
                    testName,
                    "FAIL"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onStart(ITestContext context) {

        System.out.println("Test Suite Started");
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("Test Suite Finished");
    }
}