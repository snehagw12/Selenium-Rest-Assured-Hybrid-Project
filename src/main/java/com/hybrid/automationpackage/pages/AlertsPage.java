package com.hybrid.automationpackage.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AlertsPage {

	WebDriver driver;

	// Locators
	@FindBy(xpath = "//*[text()='Alerts, Frame & Windows']")
	private WebElement alertMainWidget;

	@FindBy(xpath = "//span[text()='Alerts']")
	private WebElement alertSubWidget;

	@FindBy(xpath = "//button[@id='alertButton']")
	private WebElement simpleAlert;

	@FindBy(xpath = "//button[@id='timerAlertButton']")
	private WebElement timeBasedAlert;

	@FindBy(xpath = "//button[@id='confirmButton']")
	private WebElement confirmationAlert;

	@FindBy(xpath = "//span[contains(text(),'You selected')]")
	private WebElement resultConfirmationAlert;

	@FindBy(xpath = "//button[@id='promtButton']")
	private WebElement promptAlert;

	@FindBy(xpath = "//h1[text()='Alerts']")
	private WebElement alertHeading;

	// Page Actions
	public void clickAlertMainWidget() {
		alertMainWidget.click();
	}

	public String getTitleHeading() {
		return alertHeading.getText();
	}

	public void clickAlertSubWidget() {
		alertSubWidget.click();
	}

	public void clickSimpleAlert() {
		simpleAlert.click();
	}

	public void clickTimerAlert() {
		timeBasedAlert.click();
	}

	public void clickConfirmationAlert() {
		confirmationAlert.click();
	}

	public String getConfirmationAlertResultText() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// Wait until result text is visible
		wait.until(ExpectedConditions.visibilityOf(resultConfirmationAlert));

		// Return the text
		return resultConfirmationAlert.getText();
	}

	public void clickPromptAlert() {
		promptAlert.click();
	}

	public void enterNameInPromptAlert(String name) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(name);
		alert.accept();
	}

	// Constructor
	public AlertsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	// Simple alert
	public String getSimpleAlertTextAndAccept() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    // Wait until alert is present
	    Alert alert = wait.until(ExpectedConditions.alertIsPresent());

	    String alertText = alert.getText();
	    alert.accept();

	    return alertText;
	}

	

	// Timer alert
	public String getTimerAlertTextAndAccept() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	    String text = alert.getText();
	    alert.accept();
	    return text;
	}

	// Confirmation alert
	public String getConfirmationAlertTextAndAccept() {
	    Alert alert = driver.switchTo().alert();
	    String text = alert.getText();
	    alert.accept();
	    return text;
	}
	public String acceptConfirmAlertAndGetResultText() {

	    Alert alert = driver.switchTo().alert();
	    alert.accept();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.visibilityOf(resultConfirmationAlert));

	    return resultConfirmationAlert.getText();
	}

}
