package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {
    
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "a.oxd-main-menu-item[href='/web/index.php/pim/viewPimModule']")
    public WebElement pimMenu;

    // Action method
    public void clickPIM() {
        Actions act = new Actions(driver);
        act.moveToElement(pimMenu).click().perform();
    }
}
