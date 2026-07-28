package com.hybrid.automationpackage.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationFormPage {

    WebDriver driver;
    JavascriptExecutor js = (JavascriptExecutor) driver;

    @FindBy(xpath = "//span[text()='Practice Form']")
    private WebElement practiceTab;

    @FindBy(xpath = "//div[text()='Forms']")
    private WebElement formsTab;

    @FindBy(id = "firstName")
    private WebElement firstName;

    @FindBy(xpath= "//input[@id='lastName']")
    private WebElement lastName;

    @FindBy(xpath= "//input[@id='userEmail']")
    private WebElement email;

    @FindBy(id="userNumber")
    private WebElement mobileNumber;

    @FindBy(xpath="//input[@id='dateOfBirthInput']")
    private WebElement dobInput;

    @FindBy(xpath="//textarea[@id='currentAddress']")
    private WebElement currentAddress;

    @FindBy(xpath="//label[text()='Female']")
    private WebElement radiobuttonInput;
    
    @FindBy(xpath="//*[contains(@id,'stateCity-wrapper')]")
    private WebElement stateDropDowm;
    
    @FindBy(xpath="//input[@id='subjectsInput']")
    private WebElement subjectTextField;
    
   @FindBy(xpath="//div[@id='stateCity-wrapper']//div[3]")
    private WebElement selectCity;
    
    @FindBy(xpath = "//button[text()='Submit']")
    private WebElement submitButton;
    
    @FindBy(xpath = "//label[text()='Sports']")
    private WebElement sportsHobbyLabel;

    @FindBy(id = "hobbies-checkbox-1")
    private WebElement sportsHobbyCheckbox;
    
    // Dropdown container/input
    @FindBy(xpath = "//div[contains(text(),'Select State')]")
    private WebElement stateDropDown;
    
    @FindBy(xpath = "//div[contains(text(),'Haryana')]")
    private WebElement stateDropDownHaryana;
    
    @FindBy(xpath = "//div[contains(text(),'Select City')]")
    private WebElement cityDropDown;
    
    @FindBy(xpath = "//div[contains(text(),'Panipat')]")
    private WebElement cityDropDownPanipat;
    
    @FindBy(xpath = "//div[@id='example-modal-sizes-title-lg']")
    private WebElement popUpSubmitButton;
    // ---------- Constructor ----------

    public RegistrationFormPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // ---------- Page Actions ----------
    
    public String getSubmitSuccessText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.visibilityOf(popUpSubmitButton)
        ).getText().trim();
    }


    // Method to select a state
    public void selectState() {
    	((JavascriptExecutor) driver)
        .executeScript("arguments[0].scrollIntoView(true);", stateDropDown);
        stateDropDown.click();
        stateDropDownHaryana.click();
    }
 // Method to select a city
    public void selectCity() throws InterruptedException {
    	cityDropDown.click();
    	Thread.sleep(1000);
        cityDropDownPanipat.click();

    }
 // Common scroll
    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
    

    // Safe click for Sports
    public void selectSportsHobby() {
        scrollToElement(sportsHobbyLabel);
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", sportsHobbyLabel);
    }
    
    public void clearAndEnterText() {
    	dobInput.clear();              // Clear existing text
    }
   

    public void clickFormsTab() {
        formsTab.click();
    }
    

    public void clickPracticeForm() {
        practiceTab.click();
    }

    public void enterFirstName(String value) {
        firstName.sendKeys(value);
    }

    public void enterLastName(String value) {
        lastName.sendKeys(value);
    }

    public void enterEmail(String value) {
        email.sendKeys(value);
    }

    public void selectGender() {
    radiobuttonInput.click();
    }

    public void enterMobileNumber(String value) {
        mobileNumber.sendKeys(value);
    }
    
    public void selectDateFromCalendar(String day, String month, String year) {

        dobInput.click();

        // Select month
        new Select(driver.findElement(By.className("react-datepicker__month-select")))
                .selectByVisibleText(month);

        // Select year
        new Select(driver.findElement(By.className("react-datepicker__year-select")))
                .selectByVisibleText(year);

        // Select day
        driver.findElement(By.xpath(
            "//div[contains(@class,'react-datepicker__day') and text()='" + day + "']"
        )).click();
    }


    public void enterAddress(String value) {
        currentAddress.sendKeys(value);
    }

    public void subjectField(String subject) {
    	subjectTextField.sendKeys(subject);
    }
    
 
    public void clickSubmit() {
        submitButton.click();
    }
}
