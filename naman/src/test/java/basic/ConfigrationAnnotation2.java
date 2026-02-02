package basic;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseClass;

public class ConfigrationAnnotation2 extends BaseClass {
	
	@Test
	public void main() {
		String data = "Mobile";
		WebElement ele = driver.findElement(By.id("small-searchterms"));
		ele.sendKeys(data);
		
		if(data.equals(ele.getAttribute("value"))) {
			System.out.println("test success");
		}
		else {
			logout();
			fail("UnSuccess");
		}
	}

}
