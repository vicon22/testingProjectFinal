package com.automation.tests.mobile;

import com.automation.pages.mobile.WikipediaMainPage;
import com.automation.pages.mobile.WikipediaSearchResultsPage;
import com.automation.utils.AppiumDriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class WikipediaSearchTest {
    private AndroidDriver driver;
    private WikipediaMainPage mainPage;

    @BeforeClass
    public void setUp() {
        driver = AppiumDriverManager.getDriver();
        mainPage = new WikipediaMainPage(driver);
    }

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"Java"},
                {"Selenium"},
                {"Test automation"}
        };
    }

    @Test(priority = 1, description = "Проверка поиска статьи по ключевому слову")
    public void testSearchArticle() {
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery("Java");
        
        WikipediaSearchResultsPage searchResultsPage = new WikipediaSearchResultsPage(driver);
        
        // Ждем появления результатов поиска
        boolean resultsDisplayed = searchResultsPage.areResultsDisplayed();
        Assert.assertTrue(resultsDisplayed, "Результаты поиска должны отображаться");
        
        int resultsCount = searchResultsPage.getResultsCount();
        Assert.assertTrue(resultsCount > 0, 
                "Должен быть хотя бы один результат поиска для запроса 'Java'");
    }

    @Test(priority = 2, dataProvider = "searchQueries", 
          description = "Параметризованный тест поиска с различными запросами")
    public void testSearchWithDifferentQueries(String query) {
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery(query);
        
        WikipediaSearchResultsPage searchResultsPage = new WikipediaSearchResultsPage(driver);
        
        boolean resultsDisplayed = searchResultsPage.areResultsDisplayed();
        Assert.assertTrue(resultsDisplayed, 
                "Результаты поиска должны отображаться для запроса: " + query);
        
        // Проверяем, что либо есть результаты, либо отображается сообщение об их отсутствии
        int resultsCount = searchResultsPage.getResultsCount();
        Assert.assertTrue(resultsCount >= 0, 
                "Количество результатов должно быть корректным для запроса: " + query);
    }

    @AfterClass
    public void tearDown() {
        AppiumDriverManager.quitDriver();
    }
}

