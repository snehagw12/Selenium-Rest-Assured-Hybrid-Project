package com.hybrid.automationpackage.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;


public class ScreenshotUtil {

    private static String getTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    public static String captureScreenshot(WebDriver driver, String testName) {

        String screenshotDir =
                System.getProperty("user.dir") + "/test-output/screenshots/";

        new File(screenshotDir).mkdirs();

        String screenshotPath = screenshotDir
                + testName + "_" + getTimeStamp() + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(screenshotPath);

        try {
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return screenshotPath; //Used by ExtentListener
    }
}
