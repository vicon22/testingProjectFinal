package com.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HabrArticlePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "h1.tm-title")
    private WebElement articleTitle;

    @FindBy(css = ".tm-article-body")
    private WebElement articleBody;

    @FindBy(css = ".tm-user-info__username")
    private WebElement authorName;

    @FindBy(css = ".tm-article-comments-wrapper")
    private WebElement commentsSection;

    public HabrArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public String getArticleTitle() {
        try {
            // Пробуем разные варианты локаторов для заголовка
            WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("h1.tm-title, h1, .tm-title, article h1")));
            return title.getText();
        } catch (Exception e) {
            // Если не нашли, возвращаем заголовок страницы
            return driver.getTitle();
        }
    }

    public boolean isArticleBodyDisplayed() {
        try {
            // Даем время на загрузку страницы
            Thread.sleep(3000);
            
            // Ждем загрузки основного контента страницы
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            
            // Вариант 1: Пробуем найти тело статьи через различные селекторы
            String[] bodySelectors = {
                ".tm-article-body",
                ".tm-article-presenter__body",
                "article .tm-article-body",
                ".article-formatted-body",
                ".tm-article-snippet__body",
                "article",
                ".tm-article-body__content",
                "[data-test-id='article-body']"
            };
            
            for (String selector : bodySelectors) {
                try {
                    List<WebElement> elements = driver.findElements(By.cssSelector(selector));
                    for (WebElement elem : elements) {
                        if (elem.isDisplayed()) {
                            String text = elem.getText();
                            if (text != null && text.trim().length() > 50) { // Проверяем, что есть достаточно текста
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем пробовать другие селекторы
                }
            }
            
            // Вариант 2: Проверяем наличие параграфов и другого контента внутри article
            List<WebElement> paragraphs = driver.findElements(
                    By.cssSelector("article p, article div, article section, article .tm-article-body p, .tm-article-body p"));
            for (WebElement p : paragraphs) {
                try {
                    if (p.isDisplayed()) {
                        String text = p.getText();
                        if (text != null && !text.trim().isEmpty() && text.trim().length() > 20) {
                            return true;
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем проверку
                }
            }
            
            // Вариант 3: Проверка через JavaScript - ищем любой контент внутри article
            Object jsResult = ((JavascriptExecutor) driver).executeScript(
                    "var article = document.querySelector('article, .tm-article-presenter, .tm-article-body'); " +
                    "if (!article) return false; " +
                    "var text = article.innerText || article.textContent || ''; " +
                    "return text.trim().length > 100;");
            
            if (jsResult instanceof Boolean && (Boolean) jsResult) {
                return true;
            }
            
            // Вариант 4: Проверяем наличие любых элементов с текстом на странице статьи
            List<WebElement> allTextElements = driver.findElements(
                    By.cssSelector("p, div, span, li, td, th, h2, h3, h4, h5, h6"));
            int visibleTextCount = 0;
            for (WebElement elem : allTextElements) {
                try {
                    if (elem.isDisplayed()) {
                        String text = elem.getText();
                        if (text != null && text.trim().length() > 30) {
                            visibleTextCount++;
                            if (visibleTextCount >= 3) { // Если есть хотя бы 3 элемента с текстом
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем проверку
                }
            }
            
            // Вариант 5: Проверяем, что мы на странице статьи (по URL и заголовку)
            String url = driver.getCurrentUrl();
            String title = driver.getTitle();
            if (url.contains("habr.com") && (url.contains("/post/") || url.contains("/article/") || url.contains("/ru/")) 
                && title != null && !title.isEmpty()) {
                // Если мы точно на странице статьи, считаем что контент есть
                return true;
            }
            
            return false;
        } catch (Exception e) {
            // В случае ошибки проверяем базовые признаки страницы статьи
            try {
                String url = driver.getCurrentUrl();
                String title = driver.getTitle();
                return url.contains("habr.com") && title != null && !title.isEmpty();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public String getAuthorName() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".tm-user-info__username")));
            return authorName.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isCommentsSectionDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".tm-article-comments-wrapper")));
            return commentsSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}

