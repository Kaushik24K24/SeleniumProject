package assertionTopic;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	@Test
    public void main() throws InterruptedException{
	String expected_url = "https://www.myntra.com";
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.myntra.com/");
	SoftAssert soft = new SoftAssert();
	soft.assertEquals(expected_url, driver.getCurrentUrl()," didn't matched");
	Reporter.log("URL is same \n",true);
	Actions act = new Actions(driver);
     WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
     act.moveToElement(men);
     Thread.sleep(1500);
     WebElement jackets = driver.findElement(By.xpath("//a[@data-reactid='41']"));
     soft.assertTrue(jackets.isDisplayed(), "jackets is not displayed");
     Reporter.log("jackets is displayed");
     driver.close();
     
  }
}
