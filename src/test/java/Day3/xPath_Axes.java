package Day3;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPath_Axes {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/"); 
		
		driver.manage().window().maximize();
		// TODO Auto-generated method stub
		boolean Xpath_Axes=driver.findElement(By.xpath("//div[@a='Log in']/parent::div[@class='header-links']")).isDisplayed();
	
	System.out.println(Xpath_Axes);
	
	
	
	
	}

}
