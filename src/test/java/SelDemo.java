import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelDemo {
//	ACTION TAHT I WANT TO PERFORM
	
	//Basic TestCases
	
	/*1)Lounch the browser
	2)Open the url http://demo.flpkart.com/
	3)vaalidate title should be "your store"
	4)close browser
	*/

	public static void main(String[] args) {
//1) Lounching the browser(chrome)
		
		ChromeDriver driver= new ChromeDriver();
		
		//chromeDriver is the class an driver is the obejct that refers to the class ChromeDriver
		
		//here as i created the driver object for the cromeDriver class the ChromeDriver() cunstrostor is automatically gets invoked

		//my chrome will automatically get open/onvoked
		
//2) Open the url https://www.youtube.com/
		
		WebDriver webD = new ChromeDriver();
		//by this method also we can invoke the chrome browser
       // here webDrive is the interface  of the  java
				
		webD.get("https://demo.opencart.com/");
		
		//get method will open the url on the browser which is aldready lounched by this WebDriver webD = new ChromeDriver();
				
//3)validate title should be "your store"	
		
	String acc_title =	webD.getTitle();
	if(acc_title.equals("Your Store")) {
		System.out.println("passed");
	}else {
		System.out.println("Failed");
	}
	
	webD.close();
	
}
}