package utils;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String name) {
        try {
        	WebElement featuredProducts=driver.findElement(By.xpath("//div[@class='clip-page-container']"));
    		
    		File sourcefile=featuredProducts.getScreenshotAs(OutputType.FILE);
    		File targetfile=new File(System.getProperty("user.dir")+"\\screenshots\\"+name+".png");
    		sourcefile.renameTo(targetfile);
        	/*File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            
           File dest = new File("./screenshots/" + name + ".png");
            FileHandler.copy(src, dest);*/
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }
}