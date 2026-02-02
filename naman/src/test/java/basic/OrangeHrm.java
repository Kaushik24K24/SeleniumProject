package basic;

import static org.testng.Assert.fail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseClassHRM;

public class OrangeHrm extends BaseClassHRM{
	@Test
	public void main() {
		List<WebElement> dash = driver.findElements(By.xpath("//h6[text()='Dashboard']"));
		if(dash.isEmpty()) {
			fail("UnSuccessfull");
		}else {
			System.out.println("Successfull");
		}
	}

}
