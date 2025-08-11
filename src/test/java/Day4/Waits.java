package Day4;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(20));
		
		WebDriverWait myWait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().window().maximize();
		WebElement wait1=myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search store']")));
		
		driver.findElement(By.xpath("//input[@placeholder='Search store']")).sendKeys("Lenovo IdeaCentre");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	}

}
