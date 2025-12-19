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

    // Список статей в результатах поиска
    @FindBy(css = "article[data-test-id='articles-list-item']")
    private List<WebElement> articles;

    // Заголовки статей в результатах
    @FindBy(css = "a[data-test-id='article-snippet-title-link']")
    private List<WebElement> resultTitles;

    public HabrSearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isSearchResultsDisplayed() {
        try {
            // Ждем загрузки страницы результатов поиска
            // Проверяем наличие либо статей, либо сообщения об отсутствии результатов
            boolean hasArticles = false;
            boolean hasNoResultsMessage = false;
            
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("article[data-test-id='articles-list-item']")));
                hasArticles = true;
            } catch (Exception e) {
                // Статьи не найдены, проверяем сообщение об отсутствии результатов
                try {
                    // Проверяем различные варианты сообщения об отсутствии результатов
                    List<WebElement> noResultsElements = driver.findElements(
                            By.xpath("//*[contains(translate(text(), 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ', 'абвгдеёжзийклмнопрстуфхцчшщъыьэюя'), 'ничего не найдено') or contains(text(), 'Nothing found')]"));
                    if (!noResultsElements.isEmpty()) {
                        hasNoResultsMessage = true;
                    }
                } catch (Exception ex) {
                    // Ни статей, ни сообщения не найдено - возможно страница еще загружается
                }
            }
            
            // Обновляем список элементов после ожидания
            PageFactory.initElements(driver, this);
            
            // Возвращаем true, если страница загрузилась (есть либо статьи, либо сообщение)
            return hasArticles || hasNoResultsMessage || !articles.isEmpty();
        } catch (Exception e) {
            System.out.println("Ошибка при проверке результатов поиска: " + e.getMessage());
            return false;
        }
    }

    public int getResultsCount() {
        try {
            // Ждем загрузки страницы результатов
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("article[data-test-id='articles-list-item']")));
            } catch (Exception e) {
                // Если статей нет, проверяем сообщение об отсутствии результатов
                try {
                    List<WebElement> noResultsElements = driver.findElements(
                            By.xpath("//*[contains(translate(text(), 'АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ', 'абвгдеёжзийклмнопрстуфхцчшщъыьэюя'), 'ничего не найдено') or contains(text(), 'Nothing found')]"));
                    if (noResultsElements.isEmpty()) {
                        // Даем дополнительное время на загрузку
                        Thread.sleep(2000);
                    }
                } catch (Exception ex) {
                    // Ни статей, ни сообщения не найдено - страница все равно загрузилась
                }
            }
            
            // Обновляем список элементов после ожидания
            PageFactory.initElements(driver, this);
            
            return articles.size();
        } catch (Exception e) {
            // Если произошла ошибка, возвращаем 0
            System.out.println("Ошибка при подсчете результатов: " + e.getMessage());
            return 0;
        }
    }

    public String getSearchQuery() {
        // Извлекаем запрос из URL с правильным декодированием
        try {
            String url = driver.getCurrentUrl();
            if (url.contains("q=")) {
                String queryParam = url.substring(url.indexOf("q=") + 2);
                if (queryParam.contains("&")) {
                    queryParam = queryParam.split("&")[0];
                }
                return java.net.URLDecoder.decode(queryParam, java.nio.charset.StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при извлечении поискового запроса: " + e.getMessage());
        }
        return "";
    }

    public void clickFirstResult() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[data-test-id='article-snippet-title-link']")));
            if (!resultTitles.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(resultTitles.get(0)));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resultTitles.get(0));
            }
        } catch (Exception e) {
            // Если не удалось найти ссылку, кликаем на первую статью
            if (!articles.isEmpty()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", articles.get(0));
            }
        }
    }
}

