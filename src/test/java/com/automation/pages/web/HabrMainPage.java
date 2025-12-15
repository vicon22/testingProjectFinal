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

    // Поиск может быть через разные селекторы
    private WebElement searchInput;

    private WebElement searchButton;

    // Ссылка на все потоки может быть в меню
    private WebElement allStreamsLink;

    @FindBy(css = "a[href*='/ru/hub/']")
    private WebElement hubsLink;

    @FindBy(css = "a[href*='/ru/companies/']")
    private WebElement companiesLink;

    @FindBy(css = "article.tm-articles-list__item")
    private List<WebElement> articles;

    @FindBy(css = "h2.tm-title a")
    private List<WebElement> articleTitles;

    public HabrMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://habr.com");
        // Увеличиваем таймаут ожидания загрузки страницы
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            // Даем дополнительное время на загрузку контента
            Thread.sleep(3000);
            // Закрываем cookie banner если он появился
            closeCookieBanner();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Если не удалось дождаться body, продолжаем
        }
    }

    public void search(String query) {
        // Пробуем разные варианты локаторов для поиска
        WebElement searchField = null;
        try {
            // Вариант 1: Прямое поле поиска
            searchField = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='search'], input[placeholder*='поиск'], input[name='q'], .tm-header-user-menu__search input")));
        } catch (Exception e1) {
            try {
                // Вариант 2: Кнопка поиска, которая открывает поле
                WebElement searchIcon = driver.findElement(By.cssSelector(".tm-header-user-menu__search, [aria-label*='Поиск'], .search-btn"));
                searchIcon.click();
                searchField = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("input[type='search'], input[placeholder*='поиск'], input[name='q']")));
            } catch (Exception e2) {
                // Вариант 3: Прямой переход на страницу поиска
                driver.get("https://habr.com/ru/search/?q=" + query);
                return;
            }
        }
        
        if (searchField != null) {
            searchField.clear();
            searchField.sendKeys(query);
            searchField.submit();
        }
    }

    public void clickAllStreams() {
        // Пробуем разные варианты перехода на страницу "Все потоки"
        try {
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='/ru/all/'], a[href='/ru/all/'], .tm-main-menu__item-link[href*='all']")));
            link.click();
        } catch (Exception e) {
            // Если ссылка не найдена, переходим напрямую по URL
            driver.get("https://habr.com/ru/all/");
        }
    }

    public void clickHubs() {
        wait.until(ExpectedConditions.elementToBeClickable(hubsLink));
        hubsLink.click();
    }

    public void clickCompanies() {
        wait.until(ExpectedConditions.elementToBeClickable(companiesLink));
        companiesLink.click();
    }

    public boolean isArticlesDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card")));
            List<WebElement> foundArticles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card"));
            return !foundArticles.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public int getArticlesCount() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card")));
            List<WebElement> foundArticles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, article.tm-articles-list__item, .tm-article-card"));
            return foundArticles.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstArticle() {
        // Сначала закрываем cookie banner, если он есть
        closeCookieBanner();
        
        try {
            List<WebElement> titles = driver.findElements(
                    By.cssSelector("h2.tm-title a, .tm-title__link, article a, .tm-article-card__title a"));
            if (!titles.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(titles.get(0)));
                // Используем JavaScript клик для обхода перекрывающих элементов
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", titles.get(0));
            }
        } catch (Exception e) {
            // Если не удалось найти, пробуем кликнуть на первый article через JavaScript
            List<WebElement> articles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, .tm-article-card"));
            if (!articles.isEmpty()) {
                try {
                    // Пробуем обычный клик
                    wait.until(ExpectedConditions.elementToBeClickable(articles.get(0)));
                    articles.get(0).click();
                } catch (Exception ex) {
                    // Если не получилось, используем JavaScript клик
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", articles.get(0));
                }
            }
        }
    }
    
    private void closeCookieBanner() {
        try {
            // Ищем кнопку закрытия cookie banner
            List<WebElement> cookieButtons = driver.findElements(
                    By.cssSelector(".fc-footer-buttons-container button, .cookie-banner button, [aria-label*='Принять'], [aria-label*='Согласен']"));
            if (!cookieButtons.isEmpty()) {
                // Ищем кнопку "Принять" или похожую
                for (WebElement button : cookieButtons) {
                    String text = button.getText().toLowerCase();
                    if (text.contains("принять") || text.contains("согласен") || text.contains("ok") || text.contains("accept")) {
                        button.click();
                        Thread.sleep(500); // Даем время на закрытие
                        break;
                    }
                }
            }
            // Альтернативный способ - скрыть через JavaScript
            ((JavascriptExecutor) driver).executeScript(
                    "var elements = document.querySelectorAll('.fc-footer-buttons-container, .cookie-banner, [id*=\"cookie\"]'); " +
                    "elements.forEach(function(el) { el.style.display = 'none'; });");
        } catch (Exception e) {
            // Если не удалось закрыть, продолжаем
        }
    }

    public String getFirstArticleTitle() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("h2.tm-title a, .tm-title__link, article a, .tm-article-card__title a")));
            List<WebElement> titles = driver.findElements(
                    By.cssSelector("h2.tm-title a, .tm-title__link, article a, .tm-article-card__title a"));
            if (!titles.isEmpty()) {
                return titles.get(0).getText();
            }
        } catch (Exception e) {
            // Пробуем получить заголовок из первого article
            List<WebElement> articles = driver.findElements(
                    By.cssSelector("article, .tm-articles-list__item, .tm-article-card"));
            if (!articles.isEmpty()) {
                try {
                    WebElement titleElement = articles.get(0).findElement(
                            By.cssSelector("h2, h3, .tm-title, a"));
                    return titleElement.getText();
                } catch (Exception ex) {
                    return "";
                }
            }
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

