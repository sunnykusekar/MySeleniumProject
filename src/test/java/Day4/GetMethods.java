package Day4;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
//1) get mothod
		driver.get("https://demo.nopcommerce.com/"); //getTitle()  getCurrentUrl() getWindowHandle() getWindowHandles() get
		Thread.sleep(5000);
		driver.get("https://www.youtube.com");

//2)getTitle()
	String Title=driver.getTitle();
	System.out.println("1. "+Title); //print the title of the web page
	
//3)getCurrentUrl() --->return the current url of the web site
	String currentUrl=driver.getCurrentUrl();
	System.out.println("2. "+currentUrl);

//4)getPageSource()--> return the page source
	String Page_source=driver.getPageSource();
	System.out.println("3. "+Page_source);
		
//5)getWindowHandles() -->get the id form the single browser window
	String id=driver.getWindowHandle();
	System.out.println("4. "+id);
	
//6)getWindowHandels()
	//Set<String> ids= new HashSet<>();
	Set<String>  ids=driver.getWindowHandles();
	 System.out.println(ids);
	 
	 

	 
	 
	 
//	<<PERFORM THE REGISTER AND THE SIGN IN ACTIONS>>
	 
//perform click action on the link
		driver.findElement(By.linkText("Register")).click();
//click on gender
		driver.findElement(By.name("Gender")).click();
	
//filld the name
		driver.findElement(By.name("FirstName")).sendKeys("sunny");
		
//fill last name
		driver.findElement(By.name("LastName")).sendKeys("kusekar");

//fill mail
		driver.findElement(By.name("Email")).sendKeys("sunnykuskar8@gmail.com");

//fill compamy name
		driver.findElement(By.name("Company")).sendKeys("Cognizant");

//fill pass word
		driver.findElement(By.name("Password")).sendKeys("Sunny@2002");
//confirm	
		driver.findElement(By.name("ConfirmPassword")).sendKeys("Sunny@2002");

//click on the button
		driver.findElement(By.id("register-button")).click();
		
//if emailid is exist the login
		driver.findElement(By.linkText("Log in")).click();
//enter the cridentials
		driver.findElement(By.name("Email")).sendKeys("sunnykusekar8@gmail.com");
//enter the pass
		driver.findElement(By.name("Password")).sendKeys("Sunny@2002");
//check the box
		driver.findElement(By.name("RememberMe")).click();

//
		driver.findElement(By.tagName("submit")).click();


	}

}
