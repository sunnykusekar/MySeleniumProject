package Day5;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
	//	driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");

//BROWSER METHOD AND NAVIGATION METHOD
		
		//Navigation method 
	//	driver.navigate().to("https://demo.nopcommerce.com/");
		//driver.navigate().to("https://demo.nopcommerce.com/register?returnUrl=%2F");
		driver.manage().window().maximize();

//		 driver.navigate().back();
//		 System.out.println(driver.getCurrentUrl());
//		driver.navigate().forward();
//		System.out.println(driver.getCurrentUrl());
//		driver.navigate().refresh();
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		Set<String> windowIds=driver.getWindowHandles();
		
		//Approach1
		List<String> windwowIdlist= new ArrayList<>(windowIds);
		
		String parentId=windwowIdlist.get(0);
	    String child_id=windwowIdlist.get(1);
		
	    for(String s:windwowIdlist) {
	    	 String windid=driver.switchTo().window(s).getCurrentUrl();
	    	 if(s.equals("hbr")) {
	    		 System.out.println(driver.getCurrentUrl());
	    	 }
	    }
	    //switch to child window
		 driver.switchTo().window(child_id);
		System.out.println(driver.getTitle());
		 //switch to parent window
		 driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		
		//aproach 2		
		
	}
}
