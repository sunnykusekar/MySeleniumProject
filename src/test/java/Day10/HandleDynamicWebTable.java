package Day10;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//DATE PICKER
public class HandleDynamicWebTable {
	
	static void selectMonthandYear(WebDriver driver,String month,String year)
	{	
	
		while(true) {
			String m=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String yr=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if(m.equals(month) && yr.equals(year)){
				break;
			}
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
				
		}
	}
	
	static void selectday(WebDriver driver,String day) {
		List<WebElement> d=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement alldate:d) {
			alldate.getText().equals(day);
			alldate.click();
			break;
		}
	}

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); //this wil
		
		HandleDynamicWebTable.selectMonthandYear(driver, "May", "2028");
		
		HandleDynamicWebTable.selectday(driver, "10");
	
		
	}
}
