package BasicMockTestCaseDWS;

import static org.testng.Assert.fail;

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

public class TestCase5 extends BaseCalss {
	public static WebDriver driver = null;
	@Test(priority = -1)
	public void verifiyURL () throws InterruptedException {
		String expectedUrl = "https://demowebshop.tricentis.com/";
		preCondition();
		if(expectedUrl.equals(driver.getCurrentUrl())) {
			System.out.println(" Correct URL");
		}else {
			fail("URL Didn't matched");
		}
	}
	
	@Test(dependsOnMethods = "verifiyURL")
	public void twitter() throws InterruptedException {
		String twitter = "https://x.com/nopCommerce";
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
			if(actual_url.equals(twitter)) {
				driver.findElement(By.xpath("//span[contains(text(),'Create account')]")).click();
//				driver.findElement(By.name("name")).sendKeys("Naman");
//				driver.findElement(By.name("email")).sendKeys("kaushik@gmail.com");
				
			}
		}
		driver.switchTo().window(parent);
		logout();
		postCloseCondition();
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
