package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EmployeeListPage extends BasePage {
    
    public EmployeeListPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
    public WebElement employeeNameInput;

    @FindBy(xpath = "(//div[@role='option'])[1]")
    public WebElement autoCompleteDropdown;
    
    @FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
    WebElement dropdownButton;

    @FindBy(xpath = "//a[text()='Logout']")
    WebElement logoutOption;
    
    public void enterEmployeeName(String empId) {
    	employeeNameInput.sendKeys(empId);
    }

    public String getAutoCompleteDropdownText() {
        return autoCompleteDropdown.getText();
    }
    
    public void clickDropdown() {
        dropdownButton.click();
    }

    public void clickLogout() {
        logoutOption.click();
    }

    
}