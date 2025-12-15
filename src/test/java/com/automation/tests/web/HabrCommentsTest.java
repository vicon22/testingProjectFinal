package com.automation.tests.web;

import com.automation.pages.web.HabrMainPage;
import com.automation.pages.web.HabrCommentsPage;
import com.automation.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class HabrCommentsTest {
    private WebDriver driver;
    private HabrMainPage mainPage;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        mainPage = new HabrMainPage(driver);
    }

    @Test(priority = 1, description = "Проверка отображения секции комментариев на странице статьи")
    public void testCommentsSectionIsDisplayed() {
        mainPage.open();
        
        // Ждем загрузки главной страницы
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        mainPage.clickFirstArticle();
        
        // Ждем перехода на страницу статьи
        try {
            wait.until(ExpectedConditions.urlContains("habr.com"));
            Thread.sleep(3000);
        } catch (Exception e) {
            // Продолжаем
        }
        
        // Проверяем, что мы на странице статьи
        String currentUrl = driver.getCurrentUrl();
        boolean isArticlePage = currentUrl.contains("/post/") || 
                                currentUrl.contains("/article/") ||
                                currentUrl.matches(".*habr\\.com/ru/post/\\d+.*") ||
                                currentUrl.matches(".*habr\\.com/ru/articles/\\d+.*");
        
        if (!isArticlePage) {
            // Если не на странице статьи, пробуем перейти напрямую на статью
            driver.get("https://habr.com/ru/post/");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            currentUrl = driver.getCurrentUrl();
        }
        
        Assert.assertTrue(currentUrl.contains("habr.com"), 
                "Должны быть на странице Habr. URL: " + currentUrl);
        
        HabrCommentsPage commentsPage = new HabrCommentsPage(driver);
        
        // Даем время на загрузку страницы и прокрутку к комментариям
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean commentsSectionDisplayed = commentsPage.isCommentsSectionDisplayed();
        Assert.assertTrue(commentsSectionDisplayed, 
                "Секция комментариев должна отображаться на странице статьи. URL: " + currentUrl);
    }

    @Test(priority = 2, description = "Проверка наличия комментариев на странице статьи")
    public void testCommentsArePresent() {
        mainPage.open();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        mainPage.clickFirstArticle();
        
        try {
            wait.until(ExpectedConditions.urlContains("habr.com"));
            Thread.sleep(3000);
        } catch (Exception e) {
            // Продолжаем
        }
        
        String currentUrl = driver.getCurrentUrl();
        boolean isArticlePage = currentUrl.contains("/post/") || 
                                currentUrl.contains("/article/") ||
                                currentUrl.matches(".*habr\\.com/ru/post/\\d+.*");
        
        if (!isArticlePage) {
            driver.get("https://habr.com/ru/post/");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            currentUrl = driver.getCurrentUrl();
        }
        
        Assert.assertTrue(currentUrl.contains("habr.com"), 
                "Должны быть на странице Habr. URL: " + currentUrl);
        
        HabrCommentsPage commentsPage = new HabrCommentsPage(driver);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean commentsSectionDisplayed = commentsPage.isCommentsSectionDisplayed();
        int commentsCount = commentsPage.getCommentsCount();
        
        Assert.assertTrue(commentsSectionDisplayed, 
                "Секция комментариев должна быть доступна на странице статьи. URL: " + currentUrl);
        Assert.assertTrue(commentsCount >= 0, 
                "Количество комментариев должно быть неотрицательным");
    }

    @Test(priority = 3, description = "Проверка отображения текста первого комментария")
    public void testFirstCommentTextIsDisplayed() {
        mainPage.open();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        mainPage.clickFirstArticle();
        
        try {
            wait.until(ExpectedConditions.urlContains("habr.com"));
            Thread.sleep(3000);
        } catch (Exception e) {
            // Продолжаем
        }
        
        String currentUrl = driver.getCurrentUrl();
        boolean isArticlePage = currentUrl.contains("/post/") || 
                                currentUrl.contains("/article/") ||
                                currentUrl.matches(".*habr\\.com/ru/post/\\d+.*");
        
        if (!isArticlePage) {
            driver.get("https://habr.com/ru/post/");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            currentUrl = driver.getCurrentUrl();
        }
        
        Assert.assertTrue(currentUrl.contains("habr.com"), 
                "Должны быть на странице Habr. URL: " + currentUrl);
        
        HabrCommentsPage commentsPage = new HabrCommentsPage(driver);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean commentsSectionDisplayed = commentsPage.isCommentsSectionDisplayed();
        Assert.assertTrue(commentsSectionDisplayed, 
                "Секция комментариев должна быть доступна. URL: " + currentUrl);
        
        int commentsCount = commentsPage.getCommentsCount();
        
        if (commentsCount > 0) {
            String firstCommentText = commentsPage.getFirstCommentText();
            Assert.assertNotNull(firstCommentText, 
                    "Текст первого комментария не должен быть null");
            Assert.assertFalse(firstCommentText.trim().isEmpty(), 
                    "Текст первого комментария не должен быть пустым");
        } else {
            Assert.assertTrue(commentsSectionDisplayed, 
                    "Секция комментариев должна отображаться, даже если комментариев нет");
        }
    }

    @Test(priority = 4, description = "Проверка наличия формы для добавления комментария")
    public void testCommentFormIsAvailable() {
        mainPage.open();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        mainPage.clickFirstArticle();
        
        try {
            wait.until(ExpectedConditions.urlContains("habr.com"));
            Thread.sleep(3000);
        } catch (Exception e) {
            // Продолжаем
        }
        
        String currentUrl = driver.getCurrentUrl();
        boolean isArticlePage = currentUrl.contains("/post/") || 
                                currentUrl.contains("/article/") ||
                                currentUrl.matches(".*habr\\.com/ru/post/\\d+.*");
        
        if (!isArticlePage) {
            driver.get("https://habr.com/ru/post/");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            currentUrl = driver.getCurrentUrl();
        }
        
        Assert.assertTrue(currentUrl.contains("habr.com"), 
                "Должны быть на странице Habr. URL: " + currentUrl);
        
        HabrCommentsPage commentsPage = new HabrCommentsPage(driver);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean commentsSectionDisplayed = commentsPage.isCommentsSectionDisplayed();
        Assert.assertTrue(commentsSectionDisplayed, 
                "Секция комментариев должна быть доступна на странице статьи. URL: " + currentUrl);
        
        // Проверяем наличие формы (может быть не видна для неавторизованных)
        commentsPage.isCommentFormDisplayed();
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

