package Day4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethod {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/");
Thread.sleep(5000);
driver.findElement(By.linkText("nopCommerce demo store")).click();

		driver.manage().window().maximize();
		
		boolean status=driver.findElement(By.xpath("//img[@alt='Picture for category Electronics']")).isDisplayed();		
	  System.out.println("is displayed: "+status);
	
		boolean result = driver.findElement(By.xpath("//input[@id='small-searchterms']")).isEnabled();
		
		System.out.println("is Enabled: "+result);
		
		
		driver.findElement(By.linkText("Register")).click();
		Thread.sleep(5000);
		WebElement  formale= driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement  forfemale= driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("before selection.....");
		System.out.println(formale.isSelected());
		System.out.println(forfemale.isSelected());
		
		System.out.println("after selection.....");

		formale.click();
		System.out.println(formale.isSelected());
		System.out.println(forfemale.isSelected());	

		Thread.sleep(1000);
		driver.close();//close only one browser window
		driver.quit(); //close all the browser windows
		
	}
}
