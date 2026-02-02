
package basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pom.Login;

public class OrangeHrmLogin {
	@Test
	public void main1() throws InterruptedException 
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Login login = new Login(driver);
		login.getUsername().sendKeys("Admin");
		login.getPassword().sendKeys("admin123");
		login.getLoginButton().click();
		Thread.sleep(3000);
		driver.close();
	}

}
