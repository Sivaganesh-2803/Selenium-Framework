package utils;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonMethods {

	 private static WebDriver driver;
	 private static WebDriverWait wait;
	

	    // Set the driver once (from BaseTest)
	    public static void setDriver(WebDriver webDriver) {
	        driver = webDriver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }
	    
	    
	    public static void waitUntilVisible(By locator) {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }
	    
	    public static WebElement findElement(By locator) {
	        try {
	            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	            return driver.findElement(locator);
	        } catch (Exception e) {
	            throw new RuntimeException("Element not found: " + locator, e);
	        }
	    }
	    public static List<WebElement> findElements(By locator) {
	        try {
	            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	            return driver.findElements(locator);
	        } catch (Exception e) {
	            return Collections.emptyList();
	        }
	    }
	
}
