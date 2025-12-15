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

public class HabrSearchResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".tm-search-results")
    private WebElement searchResults;

    @FindBy(css = ".tm-article-snippet__title-link")
    private List<WebElement> resultTitles;

    @FindBy(css = ".tm-search-results__empty")
    private WebElement emptyResultsMessage;

    @FindBy(css = "input[name='q']")
    private WebElement searchInput;

    public HabrSearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isSearchResultsDisplayed() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector(".tm-search-results, .search-results, article, .tm-article-snippet")),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector(".tm-search-results__empty, .search-empty"))
            ));
            // Проверяем наличие результатов или сообщения об их отсутствии
            List<WebElement> results = driver.findElements(By.cssSelector(".tm-article-snippet__title-link, .tm-article-snippet, article a, .search-result"));
            List<WebElement> emptyMsg = driver.findElements(By.cssSelector(".tm-search-results__empty, .search-empty"));
            return !results.isEmpty() || (!emptyMsg.isEmpty() && emptyMsg.get(0).isDisplayed());
        } catch (Exception e) {
            // Если не нашли стандартные элементы, проверяем наличие любых результатов
            try {
                List<WebElement> anyResults = driver.findElements(By.cssSelector("article, .search-result, .tm-article"));
                return !anyResults.isEmpty();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public int getResultsCount() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".tm-article-snippet__title-link, .tm-article-snippet, article, .search-result, .tm-search-results__empty")));
            List<WebElement> results = driver.findElements(
                    By.cssSelector(".tm-article-snippet__title-link, .tm-article-snippet, article a, .search-result"));
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isQueryInResults(String query) {
        if (resultTitles.isEmpty()) {
            return false;
        }
        return resultTitles.stream()
                .anyMatch(title -> title.getText().toLowerCase().contains(query.toLowerCase()));
    }

    public String getSearchQuery() {
        try {
            WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[name='q'], input[type='search'], input[placeholder*='поиск']")));
            return input.getAttribute("value");
        } catch (Exception e) {
            // Если не нашли поле, пытаемся извлечь из URL
            String url = driver.getCurrentUrl();
            if (url.contains("q=")) {
                return url.substring(url.indexOf("q=") + 2).split("&")[0];
            }
            return "";
        }
    }

    public void clickFirstResult() {
        // Сначала закрываем cookie banner, если он есть
        closeCookieBanner();
        
        try {
            List<WebElement> results = driver.findElements(
                    By.cssSelector(".tm-article-snippet__title-link, .tm-article-snippet a, article a, .search-result a"));
            if (!results.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(results.get(0)));
                try {
                    results.get(0).click();
                } catch (Exception e) {
                    // Если обычный клик не работает, используем JavaScript клик
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", results.get(0));
                }
            }
        } catch (Exception e) {
            // Если не нашли ссылки, пробуем кликнуть на первый элемент результата
            List<WebElement> articles = driver.findElements(By.cssSelector("article, .tm-article-snippet, .search-result"));
            if (!articles.isEmpty()) {
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(articles.get(0)));
                    articles.get(0).click();
                } catch (Exception ex) {
                    // Если обычный клик не работает, используем JavaScript клик
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", articles.get(0));
                }
            }
        }
    }
    
    private void closeCookieBanner() {
        try {
            // Ищем кнопку закрытия cookie banner
            List<WebElement> cookieButtons = driver.findElements(
                    By.cssSelector(".fc-footer-buttons-container button, .fc-button, .cookie-banner button, [aria-label*='Принять'], [aria-label*='Согласен'], [aria-label*='Accept'], [aria-label*='Manage options']"));
            if (!cookieButtons.isEmpty()) {
                // Ищем кнопку "Принять" или похожую
                for (WebElement button : cookieButtons) {
                    try {
                        if (button.isDisplayed()) {
                            String text = button.getText().toLowerCase();
                            String ariaLabel = button.getAttribute("aria-label");
                            if ((text.contains("принять") || text.contains("согласен") || text.contains("ok") || text.contains("accept")) ||
                                (ariaLabel != null && (ariaLabel.toLowerCase().contains("accept") || ariaLabel.toLowerCase().contains("принять")))) {
                                button.click();
                                Thread.sleep(500); // Даем время на закрытие
                                break;
                            }
                        }
                    } catch (Exception e) {
                    }
                }
            }
            // Альтернативный способ - скрыть через JavaScript
            ((JavascriptExecutor) driver).executeScript(
                    "var elements = document.querySelectorAll('.fc-footer-buttons-container, .cookie-banner, [id*=\"cookie\"], .fc-button'); " +
                    "elements.forEach(function(el) { if (el.style) el.style.display = 'none'; });");
        } catch (Exception e) {
        }
    }

    public boolean isEmptyResultsMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".tm-search-results__empty")));
            return emptyResultsMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

