package Day14;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageObjectModel {

	//Page Object Model --it is a design pattern
	
	//Test Cases
	//-------------------------------------------
	//locators
	//test methods --code---validation+Actions
	WebDriver driver;
	
	PageObjectModel(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);//this driver is applicable for the all types of the elements
		
	}
	//Locators
	@FindBy(xpath="//input[@placeholder='username']")
	WebElement txt_username;
	@FindBy(xpath="//input[@placeholder='password']")
	WebElement password;
	@FindBy(xpath="//input[@placeholder='username']")
	WebElement email;
	@FindBy(xpath="//input[@placeholder='username']")
	WebElement name;
	
	//@FindBy(tagName="a") List<WebElement> links;
	//this prints the groups or list of the links
	
	public void setUsername(String user) {
		txt_username.sendKeys(user);
	}
	public void setPassword(String pwd) {
		txt_username.sendKeys(pwd);
	}
	public void setEmail(String email) {
		txt_username.sendKeys(email);
	}
	public void clickLogin() {
		driver.findElement(null).click();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
