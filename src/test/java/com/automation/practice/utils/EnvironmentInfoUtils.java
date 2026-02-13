package com.automation.practice.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

public class EnvironmentInfoUtils {

    public static void writeEnvironmentInfo() {

        try {
            File allureResultsDir = new File("allure-results");
            allureResultsDir.mkdirs();

            File envFile = new File(allureResultsDir, "environment.properties");
//properties
            Properties props = new Properties();
            props.setProperty("Browser", "Chrome");
            props.setProperty("Execution", "Local");
            props.setProperty("Parallel", "true");
            props.setProperty("OS", System.getProperty("os.name"));
            props.setProperty("Java Version", System.getProperty("java.version"));

            FileWriter writer = new FileWriter(envFile);
            props.store(writer, "Allure Environment Info");
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
