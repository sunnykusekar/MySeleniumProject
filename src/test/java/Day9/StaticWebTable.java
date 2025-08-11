//HANDLE THE WEB TABLE
//------------------------------------------------------------------------------------------------
package Day9;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
//Static web table
	//1.find the total number of rows in the 	
	    int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("total rows: "+rows);

	//2.find total number of columns	
		int col=driver.findElements(By.xpath("//table[@name='BookTable']//tr//th")).size();
		System.out.println("total columns: "+col);
		
		
		String bookName= driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookName);

		for(int r=2;r<=rows;r++) {
			for(int c=1;c<=col;c++) {
				String v=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(v);
 
			}

		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	 
	}

}
