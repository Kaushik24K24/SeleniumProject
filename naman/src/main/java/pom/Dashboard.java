package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	
	@FindBy(className = "oxd-userdropdown-img")
	private WebElement profileImg;
	
	@FindBy(className = "oxd-userdropdown-tab")
	private WebElement dropdownMeanu;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	@FindBy(linkText = "Change Password")
	private WebElement change_pass;
	
	@FindBy(linkText = "About")
	private WebElement about;
	
	@FindBy(xpath = "//div[@class='oxd-main-menu-search']/input")
	private WebElement search;
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li/a/span")
	private WebElement admin;

	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[2]/a/span")
	private WebElement pim;
	

	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[3]/a/span")
	private WebElement leave;
	
	public Dashboard(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getProfileImg() {
		return profileImg;
	}

	public WebElement getDropdownMeanu() {
		return dropdownMeanu;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getChange_pass() {
		return change_pass;
	}

	public WebElement getAbout() {
		return about;
	}

	public WebElement getSearch() {
		return search;
	}

	public WebElement getAdmin() {
		return admin;
	}

	public WebElement getPim() {
		return pim;
	}

	public WebElement getLeave() {
		return leave;
	}
	
	
	

}
