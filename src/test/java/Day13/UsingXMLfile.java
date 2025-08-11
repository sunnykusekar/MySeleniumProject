package Day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
//used for the parallel testing

public class UsingXMLfile {
  WebDriver driver;
  @BeforeClass
  @Parameters({"browser"})
  
	void setup(String br) throws InterruptedException{
	  
	  switch(br) {
	  case "chrome":driver=new ChromeDriver();break;
	  case "edge":driver=new EdgeDriver();break;
	  case "firefox":driver=new FirefoxDriver();break;
	  default : System.out.println("invalid browser...");
	  return; //exiting from the entire method if browser is invalid
	  }
	    
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.youtube.com");
		driver.manage().window().maximize();
	}
  
  @Test(priority=1)
	void testLogo() {
	  boolean status=driver.findElement(By.xpath("//span[@class='yt-icon-shape style-scope yt-icon yt-spec-icon-shape']")).isDisplayed();
		Assert.assertEquals(status, true);
	}
  @Test(priority=2)

	void testTitle() {
	  Assert.assertEquals(driver.getTitle(), "YouTube");

		
	}
  @Test(priority=3)

	void testURL() {
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.youtube.com/");
		
	}
  @AfterClass

	void testDown() {
		driver.quit();
	}
	
	
}
