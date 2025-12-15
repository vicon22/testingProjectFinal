package com.automation.tests.web;

import com.automation.pages.web.HabrMainPage;
import com.automation.pages.web.HabrAllStreamsPage;
import com.automation.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HabrNavigationTest {
    private WebDriver driver;
    private HabrMainPage mainPage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverManager.getDriver();
        mainPage = new HabrMainPage(driver);
    }

    @Test(priority = 1, description = "Проверка навигации по разделам сайта")
    public void testNavigationToAllStreams() {
        mainPage.open();
        mainPage.clickAllStreams();
        
        HabrAllStreamsPage allStreamsPage = new HabrAllStreamsPage(driver);
        
        Assert.assertTrue(allStreamsPage.isPageLoaded(), 
                "Страница 'Все потоки' должна быть загружена");
        Assert.assertTrue(allStreamsPage.areArticlesDisplayed(), 
                "Статьи должны отображаться на странице 'Все потоки'");
    }

    @Test(priority = 2, description = "Проверка отображения статей в разделе 'Все потоки'")
    public void testArticlesInAllStreams() {
        mainPage.open();
        mainPage.clickAllStreams();
        
        HabrAllStreamsPage allStreamsPage = new HabrAllStreamsPage(driver);
        int articlesCount = allStreamsPage.getArticlesCount();
        
        Assert.assertTrue(articlesCount > 0, 
                "В разделе 'Все потоки' должна быть хотя бы одна статья");
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

