package BasicMockTestCaseDWS;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestCase2 extends BaseCalss{
	public static WebDriver driver = null;
	@Test
	public void faceBook() throws InterruptedException {
		String facebook = "https://www.facebook.com/nopCommerce";
		preCondition();
		login();
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		List<WebElement> media = driver.findElements(By.xpath("//div[contains(@class,'follow-us')]/ul/li/a"));
		for(WebElement ele:media) {
			ele.click();
			if(driver.getCurrentUrl().equals("https://demowebshop.tricentis.com/news/rss/1")) {
				driver.navigate().back();
			}
		}
		String parent = driver.getWindowHandle();
		
		Set<String> window = driver.getWindowHandles();
		for(String win : window) {
			driver.switchTo().window(win);
			String actual_url = driver.getCurrentUrl();
			if(actual_url.equals(facebook)) {
				driver.findElement(By.xpath("//div[@aria-label='Create new account']")).click();
				break;
			}
		}
//        driver.findElement(By.name("firstname")).sendKeys("Naman");
//        driver.findElement(By.name("lastname")).sendKeys("Kaushik");
		driver.switchTo().window(parent);
		
		logout();
		postQuitCondition();
	}
	 public static void preCondition() throws InterruptedException {
			String browser ="chrome";
			if(browser.equalsIgnoreCase("firefox"))
				driver = new FirefoxDriver();
			else if(browser.equalsIgnoreCase("edge"))
				driver = new EdgeDriver();
			else
				driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			Thread.sleep(1000);
			driver.navigate().to("https://demowebshop.tricentis.com/");
		}
	 
	 public static void login() throws InterruptedException {
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(1000);
	    	driver.findElement(By.id("Email")).sendKeys("kaushik24k24@gmail.com");
	    	driver.findElement(By.id("Password")).sendKeys("Kaushik24");
	    	driver.findElement(By.className("login-button")).click();
	    	Thread.sleep(1000);
		}
		
		public static void logout() {
			driver.findElement(By.xpath("//a[text()='Log out']")).click();
		}
		
		public static void postQuitCondition() {
			driver.quit();
		}
		
		public static void postCloseCondition() 
		{
			driver.close();
		}

}
