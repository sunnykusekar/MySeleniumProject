package Day13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DataProvider {
	
	WebDriver driver;
	WebElement search;
	@BeforeClass
	void setup() {
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(dataProvider="dp")
	void testLogin(String email,String pwd) throws InterruptedException{
	   driver.get("https://www.youtube.com");
		driver.manage().window().maximize();
	  search= driver.findElement(By.xpath("//input[@placeholder='Search']"));
	//  search.sendKeys("sunny");
	  driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
	  search.click();
	 //   driver.findElement(By.xpath("//input[@placeholder='Email address or username']")).sendKeys("sunnykysekar@gmail.com");
	 //  driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("sunnykysekar");
     //  driver.findElement(By.xpath("//span[@class='wf-1rzwxxs --styled-eomgWO wf-pmb9b9']")).click();
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0, 1000)");

		
	}
	
@AfterClass
	void testDown() {
		driver.close();
	}
	
//@DataProvider(name="dp")
String[][] loginData() {
	Object data[][]= {
			{"sunnykusekar@gmail.com","test123"},
			{"sunnykusekar@gmail.com","test123"}
	};
	return null;
	
}
	

}
