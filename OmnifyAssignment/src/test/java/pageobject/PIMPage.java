package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PIMPage extends BasePage {
    
    public PIMPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[normalize-space()='Add Employee']")
    private WebElement addEmployeeBtn;
    
    @FindBy(xpath = "//a[normalize-space()='Employee List']")
    private WebElement employeeListBtn;
    
    public void clickAddEmployee() {
        addEmployeeBtn.click();
    }
    
    public void clickEmployeeList() {
        employeeListBtn.click();
    }
}