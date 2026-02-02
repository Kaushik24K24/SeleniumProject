package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIM {

	@FindBy(xpath = "//label[text()='Employee Name']/../../div[2]/div/div/input")
	private WebElement empName;
	
	@FindBy(xpath = "//label[text()='Employee Id']/../../div/input")
	private WebElement empID;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submit;
	
	@FindBy(xpath = "//button[@type='submit']/../button")
	private WebElement reset;
	
	@FindBy(linkText = "Add Employee")
	private WebElement addEmp;
	
	@FindBy(xpath = "//div[@class='orangehrm-header-container']/button")
	private WebElement add;
	
	@FindBy(linkText = "Reports")
	private WebElement reports;
	
	@FindBy(xpath = "//label[text()='Supervisor Name']/../../div[2]/div/div/input")
	private WebElement supervisor;
	
	@FindBy(className = "oxd-icon bi-caret-up-fill")
	private WebElement mini;
	
	public PIM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getEmpName() {
		return empName;
	}

	public WebElement getEmpID() {
		return empID;
	}

	public WebElement getSubmit() {
		return submit;
	}

	public WebElement getReset() {
		return reset;
	}

	public WebElement getAddEmp() {
		return addEmp;
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getReports() {
		return reports;
	}

	public WebElement getSupervisor() {
		return supervisor;
	}

	public WebElement getMini() {
		return mini;
	}
	
	
}
