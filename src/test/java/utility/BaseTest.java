package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

public class BaseTest {

    public WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) throws InterruptedException {

        System.out.println("Browser from CMD = " + browser);

        if (browser.equalsIgnoreCase("chrome")) 
        {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) 
        {
            driver = new FirefoxDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) 
        {
            driver = new EdgeDriver();
        } 
        else 
        {
            throw new RuntimeException("Invalid browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.get("https://www.facebook.com");
        Thread.sleep(2000); // Just to observe the browser opening, can be removed
    }
    @Test
    public void sampleTest() 
	{
		System.out.println("Sample test executed on " + driver.getTitle());
	}

    @AfterMethod
    public void tearDown() 
    {
        driver.quit();
    }
}
