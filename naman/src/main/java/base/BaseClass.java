package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	public static WebDriver driver = null;
	   @BeforeClass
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
	   
	   @BeforeMethod
	   public static void login() throws InterruptedException {
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(1000);
	    	driver.findElement(By.id("Email")).sendKeys("kaushik24k24@gmail.com");
	    	driver.findElement(By.id("Password")).sendKeys("Kaushik24");
	    	driver.findElement(By.className("login-button")).click();
	    	Thread.sleep(1000);
		}
	   
	   @AfterMethod
	   public static void logout() {
			driver.findElement(By.xpath("//a[text()='Log out']")).click();
		}
	   
	   @AfterClass
	   public static void postQuitCondition() {
			driver.quit();
		}
}
