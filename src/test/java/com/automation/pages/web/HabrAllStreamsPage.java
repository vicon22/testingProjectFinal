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

    @FindBy(css = "article.tm-articles-list__item")
    private List<WebElement> articles;

    @FindBy(css = ".tm-tabs__tab")
    private List<WebElement> tabs;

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
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card")));
            List<WebElement> foundArticles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card"));
            return !foundArticles.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public int getArticlesCount() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card")));
            List<WebElement> foundArticles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card"));
            return foundArticles.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}

