package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class Login {
    @FindBy(name = "username")
	private WebElement username;
    
    @FindBy(css = "input[name='password'")
    private WebElement password;
    
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;
    
    @FindBy(xpath = "//div[@class='orangehrm-login-forgot']/p")
    private WebElement forgotPassword;
    
    
    
    public Login(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    }

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
    
    
	
}
