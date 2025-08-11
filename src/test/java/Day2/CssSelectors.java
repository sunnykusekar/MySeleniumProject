package Day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectors {

	public static void main(String[] args) {
		
		
WebDriver drive= new ChromeDriver();
drive.get("https://demo.nopcommerce.com/");

//this method will maz=ximize the window
drive.manage().window().maximize();

drive.findElement(By.name("q")).sendKeys("new");
//WebElement SearchID = drive.findElement(By.id("Register"));
WebElement searchLinkText=drive.findElement(By.linkText("Apple MacBook Pro"));

searchLinkText.click();

//OPTION 1

//format of the cssSelectors is input#ValueOfTheId or just #ValueOfTheId

//<input type="text" class="search-box-text ui-autocomplete-input" id="small-searchterms" autocomplete="off" name="q" placeholder="Search store" aria-label="Search store">

//find above line in the inpect page and find the id

drive.findElement(By.cssSelector("#small-searchterms")).sendKeys("hello my name is sunny");

//OPTION 2

//Tag And Class -->(.valueOfTheClass/ClassName)
//Tag.classname
//<input type="text" class="search-box-text ui-autocomplete-input" id="small-searchterms" autocomplete="off" name="q" placeholder="Search store" aria-label="Search store">
//h ere the class name is "search-box-text ui-autocomplete-inpu"

drive.findElement(By.cssSelector(".search-box-text")).sendKeys(" verna car");

//OPTION 3

//Tag And Attribute  --->("input[placeholder='search store']")
// if id and class is not available then use attribute

drive.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys(" verna car");










	}

}
