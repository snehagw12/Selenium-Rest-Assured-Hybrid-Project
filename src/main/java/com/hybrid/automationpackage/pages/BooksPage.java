package com.hybrid.automationpackage.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.HashMap;
import java.util.List;

public class BooksPage {

    WebDriver driver;

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // All book rows in the grid
  /*  @FindBy(xpath = "//div[@role='grid']//div[contains(@class,'rt-tr-group')]")
    private List<WebElement> booksList;

    // ---------------- Methods ----------------

    // Get all book elements
    public List<WebElement> getBooksList() {
        return booksList;
    }

    // Get title of a book row
    public String getTitle(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][2]")).getText();
    }

    // Get author of a book row
    public String getAuthor(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][3]")).getText();
    }

    // Get publisher of a book row
    public String getPublisher(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][4]")).getText();
    }*/
 // All book rows in the grid
    @FindBy(xpath = "//div[@role='grid']//div[contains(@class,'rt-tr-group')]")
    private List<WebElement> booksList;

    // ---------------- Methods ----------------

    // Get all book elements
    public List<WebElement> getBooksList() {
        return booksList;
    }

    // Get title of a book row
    public String getTitle(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][2]")).getText();
    }

    // Get author of a book row
    public String getAuthor(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][3]")).getText();
    }

    // Get publisher of a book row
    public String getPublisher(WebElement bookElement) {
        return bookElement.findElement(By.xpath(".//div[@class='rt-td'][4]")).getText();
    }

    // ---------------- Helper Methods ----------------

    // Get books that match a keyword in the title
    public HashMap<String, String[]> getBooksByKeyword(String keyword) {
        HashMap<String, String[]> booksMap = new HashMap<>();

        for (WebElement book : booksList) {
            String title = getTitle(book);
            if (title.toLowerCase().contains(keyword.toLowerCase())) {
                String author = getAuthor(book);
                String publisher = getPublisher(book);
                booksMap.put(title, new String[]{author, publisher});
            }
        }

        return booksMap;
    }
}

    

