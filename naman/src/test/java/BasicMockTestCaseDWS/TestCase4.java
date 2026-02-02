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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TestCase4 extends BaseCalss {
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
		WebElement sortByEle = driver.findElement(By.id("products-orderby"));
		Select sortBy = new Select(sortByEle);
		List<WebElement> options = sortBy.getOptions();
		int i=0;
		for(WebElement web : options) {
			//web.getText();
			sortByEle = driver.findElement(By.id("products-orderby"));
			sortBy = new Select(sortByEle);
			sortBy.selectByIndex(i);
			i++;
		}
		
		i=0;
		WebElement display = driver.findElement(By.id("products-pagesize"));
	
	Select dis = new Select(display);
	List<WebElement> options2 = dis.getOptions();
	
	for(WebElement web : options2) {
		//web.getText();
		display = driver.findElement(By.id("products-pagesize"));
		dis = new Select(display);
		dis.selectByIndex(i);
		i++;
	}
	
	i=0;
	WebElement view = driver.findElement(By.id("products-viewmode"));
	Select vie =new Select(view);
	List<WebElement> options3 = vie.getOptions();
	for(WebElement web:options3) {
		view = driver.findElement(By.id("products-viewmode"));
		vie =new Select(view);
		vie.selectByIndex(i);
		i++;
	}
	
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