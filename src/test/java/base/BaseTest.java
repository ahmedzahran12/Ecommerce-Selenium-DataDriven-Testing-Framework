package base;

import dtos.CheckoutData;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    public ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public WebDriver getDriver(){
        return driver.get();
    }

    public void initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//resources//environment.properties");
        prop.load(file);
        String browserName = prop.getProperty("browser");
        WebDriver localDriver = null;
        if(browserName.equalsIgnoreCase("chrome")){
            localDriver = new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox")){
            localDriver = new FirefoxDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
            localDriver = new EdgeDriver();
        }
        if(localDriver != null) {
            localDriver.manage().window().maximize();
            driver.set(localDriver);
        }
    }
    @BeforeMethod
    public LoginPage launchApplication() throws IOException {
        initializeDriver();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.goTo();
        return loginPage;
    }
    @AfterMethod
    public void tearDown(){
        if(getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    public static <T> T getJsonData(String filePath, Class<T> targetClass) throws IOException {

        String jsonContent = FileUtils.readFileToString(new File(filePath), "UTF-8");
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(jsonContent, targetClass);
    }

    public String getScreenShot(String testCaseName,WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destinationImage = System.getProperty("user.dir") + "//reports//" +testCaseName +".png";
        File file = new File(destinationImage);
        FileUtils.copyFile(source,file);
        return destinationImage;
    }

}
