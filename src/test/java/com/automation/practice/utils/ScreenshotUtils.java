package com.automation.practice.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.automation.practice.base.DriverFactory;

import io.qameta.allure.Attachment;

public class ScreenshotUtils {

	@Attachment(value = "Failure Screenshot", type = "image/png")
	public static byte[] takeScreenshot() {
	    return ((TakesScreenshot) DriverFactory.getDriver())
	            .getScreenshotAs(OutputType.BYTES);
	}
}
