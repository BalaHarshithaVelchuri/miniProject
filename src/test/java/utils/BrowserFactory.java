package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    public static WebDriver getDriver(String browser) {
        
    	WebDriver driver;
    	
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();  

        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver(); 

        }else {
            throw new RuntimeException("Browser not supported");
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;
    }
}