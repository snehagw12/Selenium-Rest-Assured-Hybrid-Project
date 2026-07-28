package com.hybrid.automation.testsUI;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.hybrid.automationpackage.base.BaseTestUI;
import com.hybrid.automationpackage.pages.RegistrationFormPage;
import utils.ExcelUtility;

public class RegistrationFormPageTest extends BaseTestUI {

  /*  private static final String EXCEL_PATH =
            RegistrationFormPageTest.class
                    .getClassLoader()
                    .getResource("ExcelData/RegistrationData.xlsx")
                    .getPath();*/

    private static final String SHEET_NAME = "Sheet1";

    @Test(
        groups = "ui",
        description = "Verify student registration form submission using Excel-driven data"
    )
    public void fillStudentRegistrationForm() throws IOException, InterruptedException {

        //ExcelUtility excel = new ExcelUtility(EXCEL_PATH);
        ExcelUtility excel = new ExcelUtility("RegistrationData.xlsx");


        String firstName = excel.getCellData(SHEET_NAME, 1, 0);
        String lastName  = excel.getCellData(SHEET_NAME, 1, 1);
        String email     = excel.getCellData(SHEET_NAME, 1, 2);
        String mobile      = excel.getCellData(SHEET_NAME, 1, 4);
        String day     = excel.getCellData(SHEET_NAME, 1, 5);
        String month    = excel.getCellData(SHEET_NAME, 1, 6);
        String year   = excel.getCellData(SHEET_NAME, 1, 7);
        String subject   = excel.getCellData(SHEET_NAME, 1, 8);
        String address   = excel.getCellData(SHEET_NAME, 1, 9);


        RegistrationFormPage registrationForm = new RegistrationFormPage(driver);

        registrationForm.clickFormsTab();
        registrationForm.clickPracticeForm();

        registrationForm.enterFirstName(firstName);
        registrationForm.enterLastName(lastName);
        registrationForm.enterEmail(email);
        registrationForm.selectGender();
        registrationForm.enterMobileNumber(mobile);

        registrationForm.selectDateFromCalendar(day, month, year);
        registrationForm.subjectField(subject);
        registrationForm.selectSportsHobby();
        registrationForm.enterAddress(address);

        registrationForm.selectState();
        registrationForm.selectCity();
        registrationForm.clickSubmit();

        Assert.assertEquals(
                registrationForm.getSubmitSuccessText(),
                "Thanks for submitting the form",
                "Form submission failed – confirmation message mismatch"
        );
    }
}
