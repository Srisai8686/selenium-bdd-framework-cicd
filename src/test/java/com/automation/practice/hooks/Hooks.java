package com.automation.practice.hooks;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LogEntries;

import com.automation.practice.base.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {

        DriverFactory.initDriver("chrome");

        // Apply severity from tags like @severity:blocker
        scenario.getSourceTagNames().forEach(tag -> {
            if (tag.startsWith("@severity:")) {
                String severity = tag.replace("@severity:", "").toLowerCase();
                Allure.label("severity", severity);
            }
        });
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();

        if (driver != null) {

            // 1️⃣ Always attach screenshot
            byte[] screenshot =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Allure.addAttachment(
                "Final Screenshot",
                "image/png",
                new ByteArrayInputStream(screenshot),
                ".png"
            );

            // 2️⃣ Attach ONLY meaningful console errors
            LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);

            StringBuilder importantLogs = new StringBuilder();

            for (LogEntry entry : logEntries) {

                String message = entry.getMessage();

                // Ignore known noisy domains
                if (entry.getLevel().toString().equals("SEVERE")
                    && !message.contains("backtrace.io")) {

                    importantLogs.append(entry.toString()).append("\n");
                }
            }

            if (importantLogs.length() > 0) {
                Allure.addAttachment(
                    "Important Browser Errors",
                    "text/plain",
                    importantLogs.toString()
                );
            }
        }

        DriverFactory.quitDriver();
    }


}
