package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
	@FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']/div[2]/input")
	private WebElement username;
	
	@FindBy(xpath = "//div[@class='oxd-autocomplete-text-input--after']/../input")
	private WebElement emplName;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submit;
	
	@FindBy(xpath = "//button[@type='submit']/../button")
	private WebElement reset;
	
	@FindBy(xpath = "//div[@class='orangehrm-header-container']/button")
	private WebElement add;
	
	@FindBy(xpath = "//span[text()='Job ' and @class='oxd-topbar-body-nav-tab-item']")
	private WebElement job;
	
	@FindBy(xpath="//span[text()='Organization ' and @class='oxd-topbar-body-nav-tab-item']")
	private WebElement organization;
	
	@FindBy(xpath ="//span[text()='Qualifications ' and @class='oxd-topbar-body-nav-tab-item']")
	private WebElement qualifications;
	
	@FindBy(linkText = "Nationalities")
	private WebElement nationalities;
	
	@FindBy(xpath = "//span[text()='Configuration ' and @class='oxd-topbar-body-nav-tab-item']")
    private WebElement configuration;
	
	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getEmplName() {
		return emplName;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getReset() {
		return reset;
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getJob() {
		return job;
	}

	public WebElement getOrganization() {
		return organization;
	}

	public WebElement getQualifications() {
		return qualifications;
	}

	public WebElement getNationalities() {
		return nationalities;
	}

	public WebElement getConfiguration() {
		return configuration;
	}
	
	
}
