package Day6;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.*;
public class HandleCheckbox {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
//	WebElement CheckBox=	driver.findElement(By.xpath("//input[@id='sunday']"));
		 
		//CheckBox.click();
//		if(CheckBox.isSelected()) {
//			System.out.println("one check box is selected");
//		}else {
//			System.out.println("the check box is not selected");
//		}
		
		
		//capturing all the checkboxes
		
		List<WebElement> totalCheckBoxes=driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']"));
	
		System.out.println(totalCheckBoxes.size());
		
		//if i want to select all the checkboxes
		//selecting all the checkboxes 
		
//		for(WebElement checkbox:totalCheckBoxes) {
//		checkbox.click();
//		checkbox.click();
//
//		}
		
		//4)select the last three checkboxes
		
//		for(int i=4;i<totalCheckBoxes.size();i++) {
//			totalCheckBoxes.get(i).click();
//		}
		
		//or select the first three checkboxes

		/*for(int i=2;i<totalCheckBoxes.size();i--) {
			totalCheckBoxes.get(i).click();
		}
*/
		//select or unselect the checkboxex
		
//		for(WebElement check:totalCheckBoxes) {
//			
//			check.click();
//		}
		
		
	Scanner sc= new Scanner(System.in)	;
	System.out.println("enter the day");
	String day= sc.nextLine();
	
	switch (day) {
	case "sunday" : driver.findElement(By.xpath("//input[@id='sunday']")).click();
	                System.out.println("sunday selected");
	                break;
	case "monday" : driver.findElement(By.xpath("//input[@id='monday']")).click();
                     System.out.println("monnday selected");
	               break;
	case "tuesday" : driver.findElement(By.xpath("//input[@id='tuesday']")).click();
                     System.out.println("thuesday selected");
                   break;
	case "wednsday" : driver.findElement(By.xpath("//input[@id='wednessday']")).click();
                     System.out.println("wednessday selected");
                     break;
	case "thursday" : driver.findElement(By.xpath("//input[@id='thursday']")).click();
                     System.out.println("thursday selected");

	break;
	case "friday" : driver.findElement(By.xpath("//input[@id='friday']")).click();
                    System.out.println("friday selected");

	break;
	case "saturday" : driver.findElement(By.xpath("//input[@id='saturday']")).click();
                       System.out.println("saturday selected");

	break;
   default : System.out.println("invalid");
	}
		
		
		
		
		
		
		
	}

}
