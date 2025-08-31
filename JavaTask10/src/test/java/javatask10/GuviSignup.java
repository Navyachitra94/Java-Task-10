package javatask10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GuviSignup {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

        String dummyName = "Sonam shah";
        String dummyEmail = "shonamshaha@test.com";
        String dummyPwd = "Testdummy@123";
        String dummyMobile = "3334539405";

        
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.manage().window().maximize();
            driver.get("https://www.guvi.in/");

            // Click Signup button (top right)
            WebElement signupBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Sign up') or contains(text(),'Sign up')]")));
            signupBtn.click();

            // Fill signup form 
            WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));  
            WebElement emailField = driver.findElement(By.id("email"));
            WebElement pwdField = driver.findElement(By.id("password"));
            WebElement mobileNumber = driver.findElement(By.id("mobileNumber"));
            
            

            nameField.sendKeys(dummyName);
            emailField.sendKeys(dummyEmail);
            pwdField.sendKeys(dummyPwd);
            mobileNumber.sendKeys(dummyMobile);

            // Click Signup button
            
            WebElement submitSignup = driver.findElement(By.xpath("//a[contains(text(),'Sign Up') or contains(text(),'Sign Up')]"));
            submitSignup.click();
            
            
            WebElement mayBeLaterBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='laterBtn']")));
            WebElement mayBeLater = driver.findElement(By.xpath("//a[@id='laterBtn']"));
            mayBeLater.click();

            // Wait for successful registration, check for dashboard element or title
            wait.until(ExpectedConditions.titleContains("GUVI | Sign Up"));    

            System.out.println("Signup successful for: " + dummyEmail);

            // Now go for login - sign out if needed, or open login page
            driver.get("https://www.guvi.in/");
            WebElement loginButton = driver.findElement(By.xpath("//a[@id='login-btn']"));
            loginButton.click();

            // Fill login form
            WebElement emailLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
            WebElement pwdLogin = driver.findElement(By.id("password"));

            emailLogin.sendKeys("navya19794@gmail.com");
            pwdLogin.sendKeys("P@ssword@629#");

            WebElement loginBtn = driver.findElement(By.xpath("//a[@id='login-btn']"));
            loginBtn.click();

            wait.until(ExpectedConditions.titleContains("Student Dashboard | GUVI"));
            String loginTitle = driver.getTitle();
            System.out.println("Login successful for: " + dummyEmail);  
            System.out.println("Title after login: " + loginTitle);
            driver.quit();
       

	}

}
