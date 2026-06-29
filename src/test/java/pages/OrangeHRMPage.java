package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
public class OrangeHRMPage {

    WebDriver driver;
    // Constructor
    public OrangeHRMPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Bing Search Box
    @FindBy(name = "q")
    WebElement searchBox;

    // Cookie Button
    @FindBy(id = "CybotCookiebotDialogBodyButtonDecline")
    WebElement cookieButton;

    // Contact Sales Button
    @FindBy(xpath = "//a[contains(text(),'Contact Sales')]")
    WebElement contactSales;

    // Form Fields
    @FindBy(id = "Form_getForm_FullName")
    WebElement fullName;

    @FindBy(id = "Form_getForm_JobTitle")
    WebElement jobTitle;

    @FindBy(id = "Form_getForm_Country")
    WebElement country;

    @FindBy(id = "Form_getForm_NoOfEmployees")
    WebElement employees;

    @FindBy(id = "Form_getForm_Email")
    WebElement email;

    @FindBy(id = "Form_getForm_CompanyName")
    WebElement company;

    @FindBy(id = "Form_getForm_Contact")
    WebElement phone;

    @FindBy(id = "Form_getForm_action_submitForm")
    WebElement submitButton;

    // Search Orange HRM Demo
    public void searchOrangeHRM() {
        searchBox.sendKeys("Orange HRM demo");
        searchBox.submit();
    }

    // Click Cookie Button
    public void clickCookie() {
        cookieButton.click();
    }

    // Click Contact Sales
    public void clickContactSales() {
        // Scroll to element
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", contactSales);

        // Click through JavaScript
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", contactSales);
    }

    // Fill Form
    public void fillForm(String name,
                         String job,
                         String countryName,
                         String employeeCount,
                         String mail,
                         String companyName,
                         String number) {

        fullName.sendKeys(name);
        jobTitle.sendKeys(job);
        Select countryDropdown = new Select(country);
        countryDropdown.selectByVisibleText(countryName);
        employees.sendKeys(employeeCount);
        email.sendKeys(mail);
        company.sendKeys(companyName);
        phone.sendKeys(number);
    }

    // Submit Form
    public void submitForm() {
        submitButton.click();
    }
}