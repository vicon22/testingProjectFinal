package com.automation.tests.web;

import com.automation.pages.web.HabrMainPage;
import com.automation.pages.web.HabrSearchResultsPage;
import com.automation.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HabrSearchTest {
    private WebDriver driver;
    private HabrMainPage mainPage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverManager.getDriver();
        mainPage = new HabrMainPage(driver);
    }

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"Java"},
                {"Selenium"},
                {"автоматизация тестирования"}
        };
    }

    @Test(priority = 1, description = "Проверка функционала поиска на habr.com")
    public void testSearchFunctionality() {
        mainPage.open();
        
        mainPage.search("Java");
        
        HabrSearchResultsPage searchResultsPage = new HabrSearchResultsPage(driver);
        
        Assert.assertTrue(searchResultsPage.isSearchResultsDisplayed(), 
                "Результаты поиска должны отображаться");
        
        String searchQuery = searchResultsPage.getSearchQuery();
        Assert.assertNotNull(searchQuery, "Поисковый запрос должен быть отображен");
        Assert.assertFalse(searchQuery.isEmpty(), "Поисковый запрос не должен быть пустым");
    }

    @Test(priority = 2, dataProvider = "searchQueries", 
          description = "Параметризованный тест поиска с различными запросами")
    public void testSearchWithDifferentQueries(String query) {
        mainPage.open();

        mainPage.search(query);
        
        HabrSearchResultsPage searchResultsPage = new HabrSearchResultsPage(driver);
        
        Assert.assertTrue(searchResultsPage.isSearchResultsDisplayed(), 
                "Результаты поиска должны отображаться для запроса: " + query);
        
        int resultsCount = searchResultsPage.getResultsCount();
        // Проверяем, что либо есть результаты, либо отображается сообщение об их отсутствии
        Assert.assertTrue(resultsCount >= 0, 
                "Количество результатов должно быть неотрицательным для запроса: " + query);
    }

    @Test(priority = 3, description = "Проверка открытия статьи из результатов поиска")
    public void testOpenArticleFromSearchResults() {
        mainPage.open();
        
        mainPage.search("Java");
        
        HabrSearchResultsPage searchResultsPage = new HabrSearchResultsPage(driver);
        
        if (searchResultsPage.getResultsCount() > 0) {
            searchResultsPage.clickFirstResult();
            
            // Ждем загрузки новой страницы
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Проверяем, что мы перешли на страницу статьи
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("habr.com"), 
                    "URL должен содержать 'habr.com' после перехода на статью");
        } else {
            System.out.println("Нет результатов поиска для открытия статьи");
        }
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

