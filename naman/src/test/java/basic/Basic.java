package basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test(priority = -5)
public class Basic {
//    @Test(priority = 2)
	public void main1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.quit();
	}
    
//    @Test(priority = 0)
   	public void main2() {
   		WebDriver driver = new ChromeDriver();
   		driver.manage().window().maximize();
   		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
   		driver.get("https://www.flipkart.com/");
   		driver.quit();
   		
   		
   	}
//    @Test(priority = 'a')
   	public void main3() {
   		WebDriver driver = new ChromeDriver();
   		driver.manage().window().maximize();
   		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
   		driver.get("https://www.amazon.in/");
   		driver.quit();
   	}
//    @Test(priority = 3)
   	public void main4() {
   		WebDriver driver = new ChromeDriver();
   		driver.manage().window().maximize();
   		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
   		driver.get("https://www.meesho.com/");
   		driver.quit();
   		
   	}
    
    
//     class basicInner{
//    	
//    @Test(priority = -1)
//    	public void main4() {
//       		WebDriver driver = new ChromeDriver();
//       		driver.manage().window().maximize();
//       		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//       		driver.get("https://www.myntra.com/");
//       		driver.quit();
//    }
//    }

}
@Test(priority = 1,enabled = false)
class Base2{
	public void main4() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.myntra.com/");
	driver.quit();
}
}
	