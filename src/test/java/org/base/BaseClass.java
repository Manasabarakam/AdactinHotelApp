package org.base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	protected static WebDriver driver;
	
	public static void loadDriver() {
	
	ChromeOptions options = new ChromeOptions();

    // 2. Create a map to configure Chrome preferences
    Map<String, Object> prefs = new HashMap<String, Object>();
    
    // This turns off the "Save card?" prompt entirely
    prefs.put("autofill.credit_card_enabled", false);
    
    // Highly recommended: Turn off the password manager prompt too while you're here
    prefs.put("profile.password_manager_enabled", false);

    // 3. Pass the preferences map into ChromeOptions
    options.setExperimentalOption("prefs", prefs);

    // 4. Initialize the driver with these customized options
    driver = new ChromeDriver(options);
    
	}
	
	public static void launchURL(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));	
	}
	
	
	
	public static WebElement waitForElementVisibility(By locator, long seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
	
	public static WebElement FindId(String id) {
		return driver.findElement(By.id(id));
	}
	
	public static WebElement FindName(String name) {
		return driver.findElement(By.name(name));
	}
	
	public static WebElement FindXpath(String xpath) {
		return driver.findElement(By.xpath(xpath));
	}
	
	public static void clickBtn(WebElement btn) {
		btn.click();
	}
	public static void sendKeys(WebElement name, String username) {
		name.sendKeys(username);
	}
	
	public static void close() {
		driver.quit();
	}
}
