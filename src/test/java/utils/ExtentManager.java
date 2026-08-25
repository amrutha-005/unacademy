package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public final class ExtentManager {
    private static ExtentReports extent;

    private ExtentManager() {}

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            File report = new File("test-output/SparkReport/Spark.html");
            File parent = report.getParentFile();
            if (parent != null) parent.mkdirs();

            ExtentSparkReporter spark = new ExtentSparkReporter(report.getPath());
            spark.config().setDocumentTitle("Unacademy Automation Report");
            spark.config().setReportName("Unacademy Java + Playwright + TestNG");
            spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "Unacademy Automation");
            extent.setSystemInfo("Framework", "Java + Playwright + TestNG");
            extent.setSystemInfo("Browser", Config.get("browser"));
            extent.setSystemInfo("Base URL", Config.get("baseUrl"));
            extent.setSystemInfo("Payment Mode", Config.get("paymentMode"));
        }
        return extent;
    }
}
