package com.hybrid.automation.testsUI;

import listeners.ExtentListener;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.hybrid.automationpackage.base.BaseTestUI;
import com.hybrid.automationpackage.pages.BooksPage;

public class BooksPageTest extends BaseTestUI {

    private static final Logger logger = LogManager.getLogger(BooksPageTest.class);

    @Test(groups = "ui")
    public void saveBooksWithKeywordJavascript() {

            BooksPage bookPage = new BooksPage(driver);

            // CHANGED: Instead of looping and calling getTitle/getAuthor/getPublisher, call page helper
            HashMap<String, String[]> booksMap = bookPage.getBooksByKeyword("Javascript");

            //   Extent logging
            ExtentListener.getTest().info("Books with keyword 'Javascript':");
            logger.info("Books with keyword 'Javascript':");

            for (String title : booksMap.keySet()) {
                String[] details = booksMap.get(title);

                ExtentListener.getTest().info("Title: " + title);
                ExtentListener.getTest().info("Author: " + details[0]);
                ExtentListener.getTest().info("Publisher: " + details[1]);

                logger.info("Title: {}", title);
                logger.info("Author: {}", details[0]);
                logger.info("Publisher: {}", details[1]);
                //The test verifies that the search/filter logic worked and returned results.
                //It checks that the booksMap contains at least one book and fails the test if it’s empty.
                Assert.assertFalse(booksMap.isEmpty(), 
                        "No books found with keyword Javascript");

            }
        
    }
}
