package testclass;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseClass {
    
    protected WebDriver driver;   // accessible in child test classes
    
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterClass
    public void tearDown() {
       driver.quit();
    }
    
    public String randomFirstName() {
        String generatedFirstName = RandomStringUtils.randomAlphabetic(5, 8);
        return generatedFirstName;
    }

    // Generate a random last name (5-10 characters)
    public String randomLastName() {
        String generatedLastName = RandomStringUtils.randomAlphabetic(5, 10);
        return generatedLastName;
    }
}