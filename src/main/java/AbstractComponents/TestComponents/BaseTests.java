package AbstractComponents.TestComponents;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.LandingPage;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;


//we are creating this class for calling one time chrome. so that we dont have to write code in every file
public class BaseTests
{

    public LandingPage landingPage;
    public WebDriver driver;
    public WebDriver initializeDriver() throws IOException
    {
        //properties class

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+
                "//src//main//java//Resources//GlobalData.properties");
        prop.load(fis);
        //To read data from cmd promt if any
        //first is condition --> if is true then second arg will be executed, if condition is false third arg will be executed
        //java ternary operators are used
        String browserName =System.getProperty("browser")!= null ? System.getProperty("browser") :prop.getProperty("browser");
        //prop.getProperty("browser");

        if(browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if (browserName.contains("headless")) //running chrome in headless mode
            {
                options.addArguments("headless");
            }
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440, 990)); //full screen
        }
        else if(browserName.equalsIgnoreCase("FireFox"))
        {
            System.out.println("Firefox");
        }

        else if(browserName.equalsIgnoreCase("Edge"))
        {
            System.out.println("Edge");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public LandingPage launchApplication() throws IOException
    {
        WebDriver driver = initializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;
    }

    public List<HashMap<String, String>> getJsonDataToMap(String Filepath) throws IOException {
        //read json file to string
        String jsonContent = FileUtils.readFileToString(new File(Filepath),
                StandardCharsets.UTF_8);

        //string to hashmap
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>()
        {
        });
        return data;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown()
    {
        driver.close();
    }

    //Taking screenshot when test case is failed
    public String getScreenshot(String testcasename, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source =ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir")+"//reports//"+testcasename +".png");
        FileUtils.copyFile(source,file);
        return System.getProperty("user.dir")+"//reports//"+testcasename +".png";
    }

}
