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

public class HabrMainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Кнопка поиска в хедере
    @FindBy(css = "a[data-test-id='search-button']")
    private WebElement searchButton;

    // Элементы статей
    @FindBy(css = "article[data-test-id='articles-list-item']")
    private List<WebElement> articles;

    // Заголовки статей
    @FindBy(css = "a[data-test-id='article-snippet-title-link']")
    private List<WebElement> articleTitles;

    public HabrMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://habr.com");
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            Thread.sleep(5000); // Увеличено время ожидания для стабильности
            closePersonalDataPopup(); // Закрываем всплывающее окно с персональными данными
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void closePersonalDataPopup() {
        try {
            System.out.println("Ожидание всплывающего окна с персональными данными (5 секунд)...");
            Thread.sleep(5000); // Ждем появления окна
            
            System.out.println("Попытка закрыть всплывающее окно...");
            
            //Селектор для кнопки "Consent" (Google Funding Choices)
            try {
                WebElement consentButton = driver.findElement(
                        By.cssSelector("button.fc-button.fc-cta-consent.fc-primary-button[aria-label='Consent']"));
                
                if (consentButton.isDisplayed() && consentButton.isEnabled()) {
                    System.out.println("✓ Найдена кнопка 'Consent' (Google Funding Choices)");
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", consentButton);
                    Thread.sleep(1000);
                    System.out.println("✓ Всплывающее окно закрыто!");
                    return;
                }
            } catch (Exception e) {
            }
            
            System.out.println("⚠ Всплывающее окно не найдено или уже закрыто");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("✗ Прервано ожидание всплывающего окна");
        } catch (Exception e) {
            System.out.println("✗ Ошибка: " + e.getMessage());
        }
    }

    public void search(String query) {
        try {
            // Используем прямой переход на страницу поиска с правильным URL-кодированием
            String encodedQuery = java.net.URLEncoder.encode(query, java.nio.charset.StandardCharsets.UTF_8);
            String searchUrl = "https://habr.com/ru/search/?q=" + encodedQuery;
            driver.get(searchUrl);
            
            // Ждем загрузки страницы результатов поиска
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            Thread.sleep(2000); // Даем время для загрузки результатов
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении поиска: " + e.getMessage());
            // Fallback: пробуем без кодирования для простых запросов
            try {
                driver.get("https://habr.com/ru/search/?q=" + query);
                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
                Thread.sleep(2000);
            } catch (Exception ex) {
                System.out.println("Критическая ошибка при поиске: " + ex.getMessage());
            }
        }
    }

    public void clickAllStreams() {
        // Прямой переход на страницу "Все потоки"
        driver.get("https://habr.com/ru/all/");
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isArticlesDisplayed() {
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

    public void clickFirstArticle() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[data-test-id='article-snippet-title-link']")));
            if (!articleTitles.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(articleTitles.get(0)));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", articleTitles.get(0));
            }
        } catch (Exception e) {
            // Если не удалось найти ссылку, кликаем на первую статью
            if (!articles.isEmpty()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", articles.get(0));
            }
        }
    }

    public String getFirstArticleTitle() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[data-test-id='article-snippet-title-link']")));
            if (!articleTitles.isEmpty()) {
                return articleTitles.get(0).getText();
            }
        } catch (Exception e) {
            return "";
        }
        return "";
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

