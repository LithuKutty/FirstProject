package Basics.TestSIte;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Loginpage extends methodsPage implements locators{
	TestData Testdata = new TestData();

	
	@BeforeTest()
	public void LoginTest() throws InterruptedException {
		
		BrowserSetup(Testdata.URL);
		LoginPage(Testdata.UserName, Testdata.PassWord);
		
	}
	
	@Test(priority = 1)
	public void AdminTest() throws InterruptedException {
		
		AdminPanel();
		
	}
	
	@Test(priority = 2, dependsOnMethods = "AdminTest")
	public void LeaveTest() throws InterruptedException {
		
		Leave();
	}
	
	@Test(priority = 3)
	public void BuzzTest() throws InterruptedException {
		Buzzpost();
	}
	
	@AfterSuite
	public void QuitBrowser() {
		driver.quit();
	}
	

}
