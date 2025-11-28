package pack34;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestOne {
	ChromeDriver driver; 
	@BeforeMethod
	public void methodone() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test(groups={"smoke"})
	public void methodtwo() {
		driver.get("https://www.nagarjunarestaurants.com/");
	}
	@Test
	public void methodthree() {
		driver.get("https://www.instagram.com/");
		
	}
	@AfterMethod
	public void cofee() {
		driver.quit();
	}
		@BeforeClass
	public void one() {
		System.out.println("class started");
	}
		@AfterClass
		public void two() {
			System.out.println("class entred");
		}
		@BeforeTest
		public void three() {
			System.out.println("test started");
			
		}
		@AfterTest
		public void four() {
			System.out.println("test entred");
			
		}
}
