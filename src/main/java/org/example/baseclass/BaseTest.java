package org.example.baseclass;
import org.example.utility.Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setUp(){
        if(Utility.fetchPropertyValue("browser").equals("chrome")) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        else if(Utility.fetchPropertyValue("browser").equals("edge")){
            driver = new EdgeDriver();
            driver.manage().window().maximize();
        }
        driver.get(Utility.fetchPropertyValue("baseUrl"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @AfterMethod
    public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }
    }