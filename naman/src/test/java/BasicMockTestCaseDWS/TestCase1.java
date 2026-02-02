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
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestCase1 extends BaseCalss{
	public static WebDriver driver = null;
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
	public void giftCard() throws InterruptedException {
		login();
		WebElement addCard = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']/../../div[3]/div[2]/input"));
		Actions act = new Actions(driver);
		act.scrollToElement(addCard).perform();
		addCard.click();
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Naman");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("naman@gmail.com");
//		driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Vishal");
//		driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("vishal@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Nothing");
		WebElement quility = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		quility.clear();
		quility.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		driver.findElement(By.linkText("shopping cart")).click();
		List<WebElement> product = driver.findElements(By.linkText("$25 Virtual Gift Card"));
		if(product.isEmpty()) {
			fail("Producted added to cart");
		}
		
		logout();
		postCloseCondition();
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
