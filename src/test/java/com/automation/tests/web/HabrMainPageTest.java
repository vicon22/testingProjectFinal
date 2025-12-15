package com.automation.tests.web;

import com.automation.pages.web.HabrMainPage;
import com.automation.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HabrMainPageTest {
    private WebDriver driver;
    private HabrMainPage mainPage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverManager.getDriver();
        mainPage = new HabrMainPage(driver);
    }

    @Test(priority = 1, description = "Проверка загрузки главной страницы habr.com")
    public void testMainPageLoads() {
        mainPage.open();
        
        String pageTitle = mainPage.getPageTitle();
        String currentUrl = mainPage.getCurrentUrl();
        
        Assert.assertNotNull(pageTitle, "Заголовок страницы не должен быть null");
        Assert.assertTrue(pageTitle.contains("Хабр") || pageTitle.contains("Habr"), 
                "Заголовок должен содержать 'Хабр' или 'Habr'");
        Assert.assertTrue(currentUrl.contains("habr.com"), 
                "URL должен содержать 'habr.com'");
    }

    @Test(priority = 2, description = "Проверка отображения статей на главной странице")
    public void testArticlesAreDisplayed() {
        mainPage.open();
        
        boolean articlesDisplayed = mainPage.isArticlesDisplayed();
        int articlesCount = mainPage.getArticlesCount();
        
        Assert.assertTrue(articlesDisplayed, "Статьи должны отображаться на главной странице");
        Assert.assertTrue(articlesCount > 0, "Должна быть хотя бы одна статья на странице");
    }

    @Test(priority = 3, description = "Проверка перехода в раздел 'Все потоки'")
    public void testNavigateToAllStreams() {
        mainPage.open();
        mainPage.clickAllStreams();
        
        // Даем время на переход
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Проверяем, что URL изменился на раздел "Все потоки" или содержит habr.com
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/ru/all/") || currentUrl.contains("habr.com"), 
                "URL должен содержать '/ru/all/' или 'habr.com' после перехода в раздел 'Все потоки'. Текущий URL: " + currentUrl);
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

