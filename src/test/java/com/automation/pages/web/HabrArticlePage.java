package com.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HabrArticlePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Заголовок статьи
    @FindBy(css = "h1[data-test-id='articleTitle']")
    private WebElement articleTitle;

    // Тело статьи
    @FindBy(css = "div[data-test-id='article-body']")
    private WebElement articleBody;

    // Имя автора
    @FindBy(css = "a[data-test-id='user-info-username']")
    private WebElement authorName;

    public HabrArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public String getArticleTitle() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("h1[data-test-id='articleTitle']")));
            return articleTitle.getText();
        } catch (Exception e) {
            return driver.getTitle();
        }
    }

    public boolean isArticleBodyDisplayed() {
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("div[data-test-id='article-body']")));
            return articleBody.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getAuthorName() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[data-test-id='user-info-username']")));
            return authorName.getText();
        } catch (Exception e) {
            return "";
        }
    }
}

