package assertionTopic;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MyntraAssert {
	@Test
	public void main() throws InterruptedException {
		String expected_url = "https://www.myntra.com/";
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		assertEquals(expected_url, driver.getCurrentUrl()," URL is not same");
		System.out.println("URL is same");
		Actions act = new Actions(driver);
         WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
         act.moveToElement(men);
         Thread.sleep(1500);
         WebElement jackets = driver.findElement(By.xpath("//a[@data-reactid='41']"));
         assertTrue(jackets.isDisplayed(), "jackets is not displayed");
         System.out.println("jackets is displayed");
         driver.close();
		
	}

}
