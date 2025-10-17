package AbstractComponents.TestComponents;

import Resources.ExtentReportNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class Listeners extends BaseTests implements ITestListener
{
    ExtentTest test;
    ExtentReports extent = ExtentReportNG.getReportObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();  //making it thread safe


    @Override
    public void onTestStart(ITestResult result)
    {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test); //unique thread is assigned, here we are pushing test variable into extentTest(thread object)
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {
        test.log(Status.PASS,"Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result)
    {
        extentTest.get().fail(result.getThrowable());
        //getting driver info --> BeseTests which takes from --> StandAloneTest
        try
        {
            //gettetstclass --> will go  to testNg.xml getrrealclass -- will go to test's class which is getting execcuted, from that class fetch whatever driver is doing

            driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        }
        catch (Exception e1)
        {
           e1.printStackTrace();
        }

        //take screenshot and attach it to report
        String filepath = null;
        try
        {
            filepath= getScreenshot(result.getMethod().getMethodName(), driver );
            extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }

    @Override
    public void onTestSkipped(ITestResult result)
    {

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result)
    {

    }

    @Override
    public void onStart(ITestContext context)
    {

    }

    @Override
    public void onFinish(ITestContext context)
    {
        extent.flush();
    }



}
