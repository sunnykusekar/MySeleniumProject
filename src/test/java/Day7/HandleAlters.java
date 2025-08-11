package Day7;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlters {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();
		driver.get("https://testpages.eviltester.com/styled/alerts/alert-test.html");
		driver.manage().window().maximize();
		
		//1)normal alert window with only OK button
		
		Alert a=driver.switchTo().alert();
		a.accept();
		
		driver.findElement(By.xpath("//input[@value='Show alert box']")).click();
		Thread.sleep(5000);
		Alert Myalert=driver.switchTo().alert();
		
		Myalert.accept(); //ok
		
		
		//OR
		//driver.
	     
	    //driver.switchTo().alert().accept();
        
		//OR
		
		//driver.switchTo().alert.dismiss();
		
		driver.findElement(By.xpath("//input[@value='Show prompt box']")).click();
		Alert myalrt=driver.switchTo().alert();
		Thread.sleep(5000);
		myalrt.sendKeys("sunny");
		String text=myalrt.getText();
		System.out.println(text);
		myalrt.accept();
		
		//or
		//myalrt.dismiss();

		
		
	}

}
