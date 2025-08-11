package Day8;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownBox {

	public static void main(String[] args) {

		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
//-------------------------------------------------------		
//DROPDOWN BOX--->
//-------------------------------------------------------
//		1)select dropdown-->
//      2)Bootstrap dropdown-->
//		3)hidden dropdown-->
//-------------------------------------------------------		
		
//1)Select Dropdown-->
//-----------------------------------------------
		
	WebElement drpCountry=	driver.findElement(By.xpath("//select[@id='country']"));
	
	//pass the drop down element
	Select country= new Select(drpCountry); 
	
	//now select the option from the dropdown
	//three methods
	//1.selectByVisibleText
	//2.selectByValue
	//3.selectByIndex
	
//   country.selectByVisibleText("India");
//   country.selectByValue("United State");
	country.selectByValue("India");
    country.selectByIndex(4);
    
		
//capture the oprions in the list type of the element
    List<WebElement> countries= country.getOptions();
    
//    for(WebElement c:countries) {
//    	System.out.println(c.getText()); //this will get all the text or countries in the console
//    }
    
//then get the total elements
    System.out.println(countries.size());   
    
   for(WebElement cntry:countries) {
	   System.out.println(cntry.getText());
   }
    
    
    
    
	}

}
