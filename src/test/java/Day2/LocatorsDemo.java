package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver drive= new ChromeDriver();
drive.get("https://www.guru99.com/");
 
WebElement searchName = drive.findElement(By.name("search"));
searchName.sendKeys("MacBook");

//or
//drive.findElement(By.name("search")).sendKeys("MacBook");
	
//locate id or find element by id

WebElement searchId=drive.findElement(By.id("mobile-header"));
	//in html --> <div id="mobile-header">
boolean status=searchId.isDisplayed();
System.out.println(status);
	
//locate the linkText and click on it

WebElement searchLinkText=drive.findElement(By.partialLinkText("About Us"));

searchLinkText.click();

//className
//List<WebElement> HeaderLinks=drive.findElements(By.className("sub-menu show-drawer active pop-animated"));
//System.out.println(HeaderLinks.size());
	
//find the TagName and size

List<WebElement> TagNameList=drive.findElements(By.tagName("a"));
System.out.println("total links in the website are "+TagNameList.size());
	
	
//find total number of the images (multiple elements)
List<WebElement> ImageList= drive.findElements(By.tagName("Img"));
System.out.println("total images in the websites are "+ImageList.size());
	



//THIS PASSES THE ARGUMENTS TO THE SEARCH ELEMENT.	

		//By.id
		//By.name
		//By.linkTst
		//By.partialLinkTest
		//By TagName
		//By.cssSelector("")
		//--->1)by tag ->(input#value)                          |
		//--->2)by class->(input.value)                         | no need to write input
		//--->3)By attribute-->("input["placeholder='xyz'"]")   |











	
	}

}
