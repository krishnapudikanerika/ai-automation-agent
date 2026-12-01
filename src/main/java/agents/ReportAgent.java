package agents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import reporting.ExtentManager;

public class ReportAgent {

    private static ExtentReports extent =
            ExtentManager.getInstance();

    public static ExtentTest createTest(
            String scenario) {

        return extent.createTest(scenario);
    }

    public static void flushReport() {

        extent.flush();

        System.out.println(
                "Extent Report Generated : reports/ExecutionReport.html");
    }
}