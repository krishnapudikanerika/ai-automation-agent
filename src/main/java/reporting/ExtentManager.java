package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            File reportDir = new File("reports");

            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            String reportPath =
                    System.getProperty("user.dir")
                            + "/reports/ExecutionReport.html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setReportName(
                    "AI Automation Agent Report");

            sparkReporter.config().setDocumentTitle(
                    "Execution Results");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo(
                    "Framework",
                    "AI Automation Agent");

            extent.setSystemInfo(
                    "Environment",
                    "QA");

            extent.setSystemInfo(
                    "Author",
                    "Krishna");

        }

        return extent;
    }
}