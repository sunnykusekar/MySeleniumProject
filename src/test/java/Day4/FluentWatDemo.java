package Day4;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWatDemo {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
FluentWait<WebDriver> waits= new FluentWait<>(driver) //this is the type of the explicit wait
.withTimeout(Duration.ofSeconds(20))
.pollingEvery(Duration.ofSeconds(2))
.ignoring(NoSuchElementException.class);


driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		
//FluentWait<WebDriver> wait = new FluentWait<>(driver)
//.withTimeout(Duration.ofSeconds(30)).
//pollingEvery(Duration.ofSeconds(2)).
//ignoring(NoSuchElementException.class);

driver.get("https://demo.nopcommerce.com/");
driver.manage().window().maximize();
			
		
driver.findElement(By.xpath("//input[@placeholder='Search store']")).sendKeys("Lenovo IdeaCentre");

		
		
		
		
		
		
	}

}
