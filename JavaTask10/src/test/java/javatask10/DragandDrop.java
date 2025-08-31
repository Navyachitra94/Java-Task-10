package javatask10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragandDrop {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
        driver.get("https://jqueryui.com/droppable/");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement iframe = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".demo-frame")));
        driver.switchTo().frame(iframe);

        // Locate source and target elements
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        // Perform drag and drop
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();

        // Verify color change
        String bgColor = target.getCssValue("background-color");
        System.out.println("Target background color after drop: " + bgColor);

        // Verify text has changed
        String targetText = target.getText();
        System.out.println("Target text after drop: " + targetText);

        // Sample assertion logic (can be enhanced)
        if (targetText.equals("Dropped!")) {
            System.out.println("Drag and drop operation successful.");
        } else {
            System.out.println("Drag and drop operation failed.");
        }
        
     // Close browser window and quit WebDriver
        driver.quit();
    } 	

	

}
