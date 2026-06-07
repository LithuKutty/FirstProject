package Basics.TestSIte;

import java.util.concurrent.TimeUnit;
import Utilities.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Utilities.ScreenshotUtil;

public class methodsPage extends TestData implements locators {
	
	WebDriver driver;
	
	
	public void BrowserSetup(String URL) {
		
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(URL);
	System.out.println("Website opened - Orange HRM");
	
	}
	
	public void LoginPage(String Username, String password) throws InterruptedException {
		
		Thread.sleep(3000);
		ScreenshotUtil.Screenshot(driver, "Loggined in");
		System.out.println(driver.findElement(locators.UserNameField).isDisplayed());
		System.out.println(driver.findElement(locators.PassWordField).isDisplayed());
		driver.findElement(locators.UserNameField).sendKeys(Username);
		driver.findElement(locators.PassWordField).sendKeys(password);
		driver.findElement(locators.LoginBtn).click();
			
	}

	public void AdminPanel() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(AdminSection).click();
		Thread.sleep(3000);
		System.out.println(driver.findElement(VerifyAdmin).isDisplayed());
		
	}
	
	public void Leave() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(LeaveLocator).click();
	}
	
	public void Buzzpost() throws InterruptedException {
		Thread.sleep(4000);
		driver.findElement(Buzzlocator).click();
		Thread.sleep(4000);
		System.out.println(driver.findElement(VerifyBuzzText).isDisplayed());
		driver.findElement(BuzzField).sendKeys(value);
		driver.findElement(BuzzPostBtn).click();
		//Verify
		Thread.sleep(4000);
		System.out.println(driver.findElement(verifyPost).isDisplayed());
	}
}
