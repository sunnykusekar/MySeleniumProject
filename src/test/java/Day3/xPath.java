package Day3;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPath {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/"); 
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//input[@name='q'][ @placeholder='Search store']")).sendKeys("sunny kusekar");

//XPATH
	
		WebElement searchName=driver.findElement(By.xpath("//*[contains(@placeholder,'Search')]"));
		//or
		//WebElement searchNames=driver.findElement(By.xpath("//*[starts-with(@placeholder,'Search')]"));

		searchName.sendKeys("serach for the serum");

//check the image is displaying or not
		
		boolean status=driver.findElement(By.xpath("//div[@class='picture']/a/img")).isDisplayed();
		System.out.println(status);
		
		
	}
}
