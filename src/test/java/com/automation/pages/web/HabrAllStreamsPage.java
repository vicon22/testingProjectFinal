package com.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HabrAllStreamsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Список статей на странице "Все потоки"
    @FindBy(css = "article[data-test-id='articles-list-item']")
    private List<WebElement> articles;

    public HabrAllStreamsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            return driver.getCurrentUrl().contains("/ru/all/") || driver.getCurrentUrl().contains("habr.com");
        } catch (Exception e) {
            return driver.getCurrentUrl().contains("habr.com");
        }
    }

    public boolean areArticlesDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("article[data-test-id='articles-list-item']")));
            return !articles.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public int getArticlesCount() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("article[data-test-id='articles-list-item']")));
            return articles.size();
        } catch (Exception e) {
            return 0;
        }
    }
}

