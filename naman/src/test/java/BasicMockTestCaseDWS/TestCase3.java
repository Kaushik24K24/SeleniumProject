package BasicMockTestCaseDWS;

import static org.testng.Assert.fail;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestCase3 extends BaseCalss{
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
	public void digital() throws InterruptedException {
		login();
		driver.findElement(By.partialLinkText("Digital downloads")).click();
		List<WebElement> product = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for(WebElement ele: product) {
			ele.click();
		}
		driver.findElement(By.linkText("shopping cart")).click();
		
		//for max price
		List<WebElement> price = driver.findElements(By.className("product-subtotal"));
		double minPrice = Double.parseDouble(price.get(0).getText());
		for(WebElement ele: price) {
			double currentPrice = Double.parseDouble(ele.getText());
			if(minPrice< currentPrice) {
				minPrice=currentPrice;
			}
		}
		
		//for max price product name
		String productName = driver.findElement(By.xpath("//span[contains(text(),'"+minPrice+"')]/../../td[3]/a")).getText();
		
		//remove the product
		driver.findElement(By.xpath("//a[contains(text(),'"+productName+"')]/../../td/input")).click();
		driver.findElement(By.name("updatecart")).click();
		
		//verifiy
		 List<WebElement> verifiyPro = driver.findElements(By.xpath("//a[contains(text(),'"+productName+"')]"));
		 if(!verifiyPro.isEmpty()) {
			 fail("Failed");
		 }
		 
		 driver.findElement(By.tagName("a")).click();
		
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
