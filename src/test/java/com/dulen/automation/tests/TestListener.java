package com.dulen.automation.tests;

import com.dulen.automation.core.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;

public class TestListener implements ITestListener {
    @SuppressWarnings("UnusedReturnValue")
    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] attachScreenshot(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            try {
                return ((TakesScreenshot) ((BaseTest) instance).getDriver()).getScreenshotAs(OutputType.BYTES);
            } catch (Exception ignored) {}
        }
        return new byte[0];
    }

    @Override public void onTestFailure(ITestResult result) { attachScreenshot(result); }
}
