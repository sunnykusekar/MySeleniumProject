package Day7;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//switch the driver to the frame to locate the elemnt\'
		
	    WebElement frame=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame);

		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("sunny");
		
		driver.switchTo().defaultContent();
		
		 WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
			driver.switchTo().frame(frame2);
			driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("vitthal");

			driver.switchTo().defaultContent();
			
			 WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
				driver.switchTo().frame(frame3);
				driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("kusekar");
				
//i frame no need to switch to the default content the original content
				driver.switchTo().frame(0);
				driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1]")).click();

				driver.switchTo().defaultContent();

				 WebElement frame4=driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
					driver.switchTo().frame(frame4);
					driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("good boy");
				
				
				
	}

}
