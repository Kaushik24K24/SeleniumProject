package DDT;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SimpleDataProvider {

	@DataProvider(name = "login1")
	public Object[][] sender(){
		Object[][] obj = new Object[2][2];
		obj[0][0]="Admin";
		obj[0][1]="admin123";
		obj[1][0]="Naman";
		obj[1][1]="naman123";
		
		return obj;
	}
	
//	@DataProvider(name = "login2")
	//public Object[][] senderExcel() throws EncryptedDocumentException, IOException{
	//	Object[][] obj =  ReadDataFromExcel.readMultipleData();
	//	return obj;
//	}
	
	@Test(dataProvider = "login2")
	public void main(String user, String pass) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		Thread.sleep(2000);
		driver.close();
	}
}
