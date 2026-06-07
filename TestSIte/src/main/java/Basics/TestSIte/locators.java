package Basics.TestSIte;

import org.openqa.selenium.By;

public interface locators {
	
	By UserNameField = By.xpath("//input[@placeholder='Username']");
	By PassWordField = By.xpath("//input[@placeholder='Password']");
	By LoginBtn = By.xpath("//button[@type='submit']");
	
	By AdminSection = By.xpath("//span[text()='Admin']");
	By VerifyAdmin = By.xpath("//div[@class='oxd-topbar-header-title']");
	By LeaveLocator = By.xpath("//span[text()='Leave']");
	
	By Buzzlocator = By.xpath("//span[text()='Buzz']");
	By VerifyBuzzText = By.xpath("//h6[text()='Buzz']");
	By BuzzField = By.xpath("//textarea[@class='oxd-buzz-post-input']");
	By BuzzPostBtn = By.xpath("//button[@type='submit']");
	public String value = "Buzz";

	By verifyPost = By.xpath("//p[text()='" + value + "']");
}
