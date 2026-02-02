package assertionTopic;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assnigment1 {
	@Test
	public void main1() throws InterruptedException {
		String expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[contains(@class,'orangehrm-login-button')]")).click();
		Thread.sleep(2000);
		assertEquals(driver.getCurrentUrl(),expected_url,"Failed to match URL");
        System.out.println("URL MAtched");
        driver.close();
	}
	
	@Test
	public void main2() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement username = driver.findElement(By.name("username"));
		WebElement password = driver.findElement(By.name("password"));
		username.sendKeys("Admin");
		//password.sendKeys("admin123");
		assertNotNull(username.getAttribute("value")," data is not present");
		assertNotNull(password.getAttribute("value")," data is not present");
		driver.close();
	}
	
 	@Test
	public void main3() throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[contains(@class,'orangehrm-login-button')]")).click();
		WebElement admin = driver.findElement(By.xpath("//span[text()='Admin']"));
		Thread.sleep(3000);
		assertNotNull(admin," Admin modules is not present");
		System.out.println(" Admin is present");
		driver.close();
 	} 

}
