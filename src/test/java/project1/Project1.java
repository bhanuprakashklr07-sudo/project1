package project1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Project1 {
	ChromeDriver driver;
	
	@BeforeMethod
	
		public void begin() {
			driver=new ChromeDriver();
			driver.manage().window().maximize();
		}
		@Test
		public void test() {
			
			driver.get("https://learnmoretechnologies.in/");
		
		}
			@Test(priority=1)
		public void practice() {
		
			
			driver.get("https://www.whatsapp.com/?lang=en");
			
		}
			@Test(groups="smoke")
			public void practiceone() {
				
				driver.get("https://www.facebook.com/");
			}
			@AfterMethod
			public void practicethree() {
				driver.quit();
			}
			@BeforeSuite
			public void mnb() {
				System.out.println("suite started");
				
				
			}
			@AfterSuite
			public void bbb() {
				System.out.println("suite entred");
			}
			
			
		
		
	}

