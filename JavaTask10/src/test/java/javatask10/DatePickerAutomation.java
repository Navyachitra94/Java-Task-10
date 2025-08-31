package javatask10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePickerAutomation {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();	
		 
	            // Maximize the window and navigate to the URL
	            driver.manage().window().maximize();
	            driver.get("https://jqueryui.com/datepicker/");

	            // Wait for page and iframe to load
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement iframe = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".demo-frame")));
	            driver.switchTo().frame(iframe);

	            // Open the datepicker widget
	            WebElement dateInput = driver.findElement(By.id("datepicker"));
	            dateInput.click();

	            // Click the next month button
	            WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Next']")));
	            nextBtn.click();

	            // Select the date "22"
	            WebElement day22 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='22']")));
	            day22.click();

	            // Print the selected date from the input field
	            String selectedDate = dateInput.getAttribute("value");
	            System.out.println("Selected date: " + selectedDate);

	        
	            // Close browser window and quit WebDriver
	            driver.quit();
	        

	}

}
