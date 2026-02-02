package DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ReadProperties {
	public static WebDriver driver;
    @Test
    public void main() throws IOException, InterruptedException{
    	Properties prop = new Properties();
    	FileInputStream file = new FileInputStream(".\\src\\test\\resources\\configuration.properties");
    	prop.load(file);
    	String browser = prop.getProperty("browser");
    	System.out.println(browser);
    	String username = prop.getProperty("username");
    	System.out.println(username);
    	String url = prop.getProperty("url");
    	System.out.println(url);
    	String password = prop.getProperty("password");
    	System.out.println(password);
    	
    	if(browser.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if(browser.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else
			driver = new ChromeDriver();
    	
    	driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(1000);
		driver.navigate().to(url);
		
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(1000);
    	driver.findElement(By.id("Email")).sendKeys(username);
    	driver.findElement(By.id("Password")).sendKeys(password);
    	driver.findElement(By.className("login-button")).click();
    	Thread.sleep(1000);
    	
//    	driver.close();
    }
}
