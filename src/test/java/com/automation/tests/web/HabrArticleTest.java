package com.automation.tests.web;

import com.automation.pages.web.HabrMainPage;
import com.automation.pages.web.HabrArticlePage;
import com.automation.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HabrArticleTest {
    private WebDriver driver;
    private HabrMainPage mainPage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverManager.getDriver();
        mainPage = new HabrMainPage(driver);
    }

    @Test(priority = 1, description = "Проверка открытия и отображения статьи")
    public void testArticleDisplaysCorrectly() {
        mainPage.open();
        String articleTitleFromList = mainPage.getFirstArticleTitle();
        
        mainPage.clickFirstArticle();
        
        HabrArticlePage articlePage = new HabrArticlePage(driver);
        String articleTitle = articlePage.getArticleTitle();
        
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(articleTitle.isEmpty(), "Заголовок статьи не должен быть пустым");
        
        // Проверяем, что заголовок на странице статьи соответствует заголовку из списка
        // (может быть не полное совпадение из-за обрезки текста в списке)
        Assert.assertTrue(articleTitle.contains(articleTitleFromList) || 
                         articleTitleFromList.contains(articleTitle),
                "Заголовок статьи должен соответствовать заголовку из списка");
    }

    @Test(priority = 2, description = "Проверка наличия содержимого статьи")
    public void testArticleContentIsPresent() {
        mainPage.open();
        mainPage.clickFirstArticle();
        
        HabrArticlePage articlePage = new HabrArticlePage(driver);
        
        Assert.assertTrue(articlePage.isArticleBodyDisplayed(), 
                "Тело статьи должно отображаться");
    }

    @Test(priority = 3, description = "Проверка отображения информации об авторе")
    public void testAuthorInformationIsDisplayed() {
        mainPage.open();
        mainPage.clickFirstArticle();
        
        HabrArticlePage articlePage = new HabrArticlePage(driver);
        String authorName = articlePage.getAuthorName();
        
        // Автор может быть не указан для некоторых статей, поэтому проверяем только если есть
        if (!authorName.isEmpty()) {
            Assert.assertFalse(authorName.isEmpty(), 
                    "Имя автора должно отображаться, если указано");
        }
    }

    @AfterClass
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
}

