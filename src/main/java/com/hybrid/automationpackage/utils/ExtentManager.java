package com.hybrid.automationpackage.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    private static String getTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    public static ExtentReports getExtentReport() {
        if (extent == null) {

            String path = System.getProperty("user.dir")
                    + "/target/reports/Test_Report_" + getTimeStamp() + ".html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Test Report");
            reporter.config().setDocumentTitle("Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
