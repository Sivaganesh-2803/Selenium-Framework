package utils;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.PropertiesReader;

public class CommonMethods {

	private static WebDriver driver;
	private static WebDriverWait wait;
	protected static long timeout = Long.parseLong(PropertiesReader.getProperty("timeout"));

	// Initializes WebDriver and WebDriverWait 
	public static void setDriver(WebDriver webDriver) {
		driver = webDriver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	}

	// Wait until the element is present in the DOM structure
	public static void waitUntilPresent(By locator) {
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
    // Returns the WebElement after checking the visisibilty 
	public static WebElement findElement(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

    // Waits for all matching elements to become visible and returns them as a list
	public static List<WebElement> findElements(By locator) {
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

    //Returns the visible text of the element
	public static String getText(By locator) {
		return findElement(locator).getText().trim();
	}

    // Sends the  value to the input field identified by the locator
	public static void sendKeys(By locator, String value) {
		findElement(locator).sendKeys(value);
	}

    // Performs click action on the element of the locator
	public static void click(By locator) {
		findElement(locator).click();
	}
    
    // Returns the value of the  attribute from the element
	public static String getAttribute(By locator, String attributeName) {
		return findElement(locator).getAttribute(attributeName);
	}

    // Checks whether the element is enabled 
	public static boolean isEnabled(By locator) {
		return findElement(locator).isEnabled();
	}

    // Checks whether the element is displayed
	public static boolean isDisplayed(By locator) {
		try {
			return findElement(locator).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}