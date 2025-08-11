package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPath {

	public static void main(String[] args) {
		
		//absulute full xpath   
		//relative xpath By.xpath("//input[@class='value']");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/"); 
		
		driver.manage().window().maximize();
		//driver.findElement(By.name("q")).sendKeys("sunny kusekar");
		
		//xPath with the single attribute
		
//	driver.findElement(By.xpath("taganme[@attribute='value']"));

	//	WebElement findTitle= driver.findElement(By.xpath("img[@title='Show products in category Electronics']"));
		
	//	findTitle.sendKeys("sunny");
		
		//this is for multiple  attribute
		driver.findElement(By.xpath("//input[@name='q'][ @placeholder='Search store']")).sendKeys("sunny kusekar");
	
		
	//for single attribute
		
		WebElement FindName=driver.findElement(By.xpath("//input[@name='q' and  @placeholder='Search store']"));
		FindName.sendKeys("sunny kusekar");
		
		driver.findElement(By.xpath("//a[text()='Build your own computer']")).click();
		
		
//XPATH
	
		WebElement searchName=driver.findElement(By.xpath("//*[contains(@name='q')]"));
		searchName.sendKeys("serach for the serum");
		
		
//html/body/div[6]/div[1]/div[2]/div[2]/form/input-->Full xPath(absulute xPath)
//*[@id="small-searchterms"] -->xPath(Relative xPath)
		
//-->(//img[@title='value'])
		//-->//img[@title='Show products in category Electronics']
	
		
	}
}
