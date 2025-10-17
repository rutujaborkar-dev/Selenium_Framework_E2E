package Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG
{
    public static ExtentReports getReportObject()
    {
        //Extentreports, ExtentSparkReporter --> responsible for creating html report
        String path = System.getProperty("user.dir")+"\\reports\\index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Web Automation Results");
        reporter.config().setDocumentTitle("Test Results");

        //responsible to drive report execution
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester","Rutuja");
        return extent;
        //entry for test case
        //extent.createTest(path);
    }
}
