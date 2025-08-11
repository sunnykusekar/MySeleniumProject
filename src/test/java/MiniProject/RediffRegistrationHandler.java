package MiniProject;
 
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
 
public class RediffRegistrationHandler {
 
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
 
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            
 
            // Navigate to Rediff homepage
            System.out.println("Browser launched successfully");
            driver.get("https://www.rediff.com");
            System.out.println("Opened Rediff homepage");
            // Click on Sign In link
            driver.findElement(By.linkText("Sign in")).click();
            System.out.println("Clicked on 'Sign in' link");
            // Click Sign In button without entering credentials
            driver.findElement(By.name("proceed")).click();
            System.out.println("Clicked on 'Sign In' without credentials");
            // Handle alert
            Alert alert1 = driver.switchTo().alert();
            String alertText1 = alert1.getText();
            System.out.println("Alert 1 Text: " + alertText1);
            if (alertText1.toLowerCase().contains("user name")) {
                System.out.println("Correct alert for empty login.");
            }
            
            alert1.accept();
            System.out.println("Login alert handled successfully");
            // Click on Forgot Password link
            driver.findElement(By.linkText("Forgot password?")).click();
            System.out.println("Clicked on 'Forgot Password' link");
            // Click Next without entering details
            driver.findElement(By.name("next")).click();
            System.out.println("Clicked on 'Next' without filling info");
            // Handle second alert
            Alert alert2 = driver.switchTo().alert();
            String alertText2 = alert2.getText();
            System.out.println("Alert 2 Text: " + alertText2);
            if (alertText2.toLowerCase().contains("rediffmail id")) {
                System.out.println("Correct alert for empty forgot password.");
            }
            alert2.accept();
            System.out.println("Forgot password alert handled");
            // Navigate back
            driver.navigate().back();
            System.out.println("Navigated back to Sign-in page");
            // Scroll down to view Privacy Policy
               JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2000); // wait for footer to load
            System.out.println("Scrolled to bottom of the page");
            // Click on Privacy Policy link at the bottom
            WebElement privacyLink = driver.findElement(By.linkText("Privacy Policy"));
            String originalWindow = driver.getWindowHandle();
            privacyLink.click();
            System.out.println("Clicked on 'Privacy Policy' link");
            // Switch to new window/tab
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
 
            // Verify new page
            System.out.println("New Tab Title: " + driver.getTitle());
            if (driver.getTitle().toLowerCase().contains("privacy")) {
                System.out.println("Privacy Policy page verified");            }
 
            // Close new tab and switch back
            driver.close();
            driver.switchTo().window(originalWindow);
            System.out.println("Switched back to original window"); 
            } catch (Exception e) {
            e.printStackTrace();
            } finally {
            driver.quit();
            System.out.println("Browser closed. All steps completed successfully 🎉");        }
    }
}
