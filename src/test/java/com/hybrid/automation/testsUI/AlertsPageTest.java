
package com.hybrid.automation.testsUI;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.hybrid.automationpackage.base.BaseTestUI;
import com.hybrid.automationpackage.pages.AlertsPage;
import listeners.ExtentListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AlertsPageTest extends BaseTestUI {

	private static final Logger logger = LogManager.getLogger(AlertsPageTest.class);

	@Test(priority = 1, groups = "ui")
	
	
	    public void handleSimpleAlert() {

	    AlertsPage alertsPage = new AlertsPage(driver);

	    alertsPage.clickAlertMainWidget();
	    logger.info("Main widget clicked");
	    ExtentListener.getTest().info("Main widget clicked");

	    alertsPage.clickAlertSubWidget();
	    logger.info("Sub widget clicked");
	    ExtentListener.getTest().info("Sub widget clicked");

	    alertsPage.clickSimpleAlert();
	    logger.info("Click Me button clicked");
	    ExtentListener.getTest().info("Click Me button clicked");

	    String alertActualMessage = alertsPage.getSimpleAlertTextAndAccept();

	    Assert.assertEquals(
	            alertActualMessage,
	            "You clicked a button",
	            "Alert message mismatch!"
	    );

	    logger.info("Alert message verified: {}", alertActualMessage);
	    ExtentListener.getTest().info("Alert message verified: " + alertActualMessage);

	    logger.info("Alert handled successfully");
	    ExtentListener.getTest().info("Alert handled successfully");
	}


	@Test(priority = 2, groups = "ui")
	public void handleTimeBasedAlert() throws InterruptedException {

		AlertsPage alertsPage = new AlertsPage(driver);

		// Navigate to Alerts tab
		alertsPage.clickAlertMainWidget();
		logger.info("Main widget clicked");
		ExtentListener.getTest().info("Main widget clicked");

		alertsPage.clickAlertSubWidget();
		logger.info("Sub widget clicked");
		ExtentListener.getTest().info("Sub widget clicked");

		alertsPage.clickTimerAlert(); // This alert appears after 5 seconds
		logger.info("Clicked Timer Alert button, waiting for alert to appear");
		ExtentListener.getTest().info("Clicked Timer Alert button, waiting for alert to appear");

		
		String alertMessage = alertsPage.getTimerAlertTextAndAccept();


		// Get alert message and assert
		//String alertMessage = alert.getText();
		logger.info("Alert appeared with message: " + alertMessage);
		ExtentListener.getTest().info("Alert appeared with message: " + alertMessage);

		Assert.assertEquals(alertMessage, "This alert appeared after 5 seconds", "Alert message mismatch!");

		// Accept the alert
		logger.info("Time-based alert accepted successfully");
		ExtentListener.getTest().info("Time-based alert accepted successfully");
	}

	@Test(priority = 3, groups = "ui")
	public void handleConfirmationAlert() {

		AlertsPage alertsPage = new AlertsPage(driver);

		// Navigate to Alerts tab
		alertsPage.clickAlertMainWidget();
		logger.info("Main widget clicked");
		ExtentListener.getTest().info("Main widget clicked");

		alertsPage.clickAlertSubWidget();
		logger.info("Sub widget clicked");
		ExtentListener.getTest().info("Sub widget clicked");

		alertsPage.clickConfirmationAlert();
		logger.info("Confirmation alert button clicked");
		ExtentListener.getTest().info("Confirmation alert button clicked");

		
		String alertActualMessage = alertsPage.getConfirmationAlertTextAndAccept();

		String alertExpectedMessage = "Do you confirm action?";

		// Assertion
		Assert.assertEquals(alertActualMessage, alertExpectedMessage, "Alert message mismatch!");

		// Logging the alert message
		logger.info("Actual alert message: " + alertActualMessage);
		ExtentListener.getTest().info("Actual alert message: " + alertActualMessage);

		// Accept the alert
		//alert.accept();
		logger.info("Alert accepted successfully");
		ExtentListener.getTest().info("Alert accepted successfully");
	}
	
	
		@Test(dependsOnMethods = "handleConfirmationAlert", groups = "ui")
		public void verifyConfirmAlertOkMessage() {

		    AlertsPage alertsPage = new AlertsPage(driver);

		    alertsPage.clickAlertMainWidget();
		    alertsPage.clickAlertSubWidget();
		    alertsPage.clickConfirmationAlert();

		    //  Alert is handled here
		    String actualMessage = alertsPage.acceptConfirmAlertAndGetResultText();

		    String expectedMessage = "You selected Ok";
		    Assert.assertEquals(actualMessage, expectedMessage,
		            "Confirm alert OK message mismatch!");
		}

	@Test(priority = 4, groups = "ui")
	public void handlePromptAlert() {

		AlertsPage alertsPage = new AlertsPage(driver);


		// Navigate to Alerts tab
		alertsPage.clickAlertMainWidget();
		logger.info("Main widget clicked");
		ExtentListener.getTest().info("Main widget clicked");

		alertsPage.clickAlertSubWidget();
		logger.info("Sub widget clicked");
		ExtentListener.getTest().info("Sub widget clicked");

		alertsPage.clickPromptAlert();
		logger.info("Prompt alert button clicked");
		ExtentListener.getTest().info("Prompt alert button clicked");

		// Enter name in prompt alert
		alertsPage.enterNameInPromptAlert("Sneha");
		logger.info("Entered name in prompt alert: Sneha");
		ExtentListener.getTest().info("Entered name in prompt alert: Sneha");

		// Validate the heading after prompt
		String actualHeading = alertsPage.getTitleHeading();
		String expectedHeading = "Alerts";
	
		logger.info("Prompt alert heading: " + actualHeading);
		ExtentListener.getTest().info("Prompt alert heading: " + actualHeading);

		Assert.assertEquals(actualHeading, expectedHeading, "Alert message mismatch!");
	}
}
