package com.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikipediaSearchResultsPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_title")
    private List<WebElement> searchResults;

    @AndroidFindBy(id = "org.wikipedia:id/search_results_list")
    private WebElement resultsList;

    @AndroidFindBy(id = "org.wikipedia:id/search_empty_message")
    private WebElement emptyMessage;

    public WikipediaSearchResultsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public boolean areResultsDisplayed() {
        try {
            wait.until(d -> resultsList.isDisplayed() || emptyMessage.isDisplayed());
            return resultsList.isDisplayed() || emptyMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getResultsCount() {
        try {
            wait.until(d -> resultsList.isDisplayed() || emptyMessage.isDisplayed());
            return searchResults.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstResult() {
        try {
            if (!searchResults.isEmpty()) {
                wait.until(d -> searchResults.get(0).isDisplayed());
                searchResults.get(0).click();
                // Даем время на загрузку статьи
                Thread.sleep(3000);
                // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
                closeWikipediaGamesModal();
            } else {
                // Пробуем найти результаты другим способом
                java.util.List<WebElement> results = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                if (!results.isEmpty()) {
                    results.get(0).click();
                    Thread.sleep(3000);
                    // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
                    closeWikipediaGamesModal();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }
    
    private void closeWikipediaGamesModal() {
        try {
            // Ищем модальное окно "Introducing Wikipedia games" и закрываем его
            Thread.sleep(1000);
            
            // Ищем крестик для закрытия
            try {
                // Поиск по тексту модального окна
                WebElement modalTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Introducing Wikipedia games')]"));
                if (modalTitle != null && modalTitle.isDisplayed()) {
                    // Ищем крестик
                    java.util.List<WebElement> closeButtons = driver.findElements(org.openqa.selenium.By.xpath(
                        "//*[@clickable='true' and (contains(@content-desc, 'close') or contains(@content-desc, 'dismiss') or " +
                        "@content-desc='X' or @content-desc='×' or contains(@resource-id, 'close'))]"));
                    for (WebElement btn : closeButtons) {
                        try {
                            if (btn.isDisplayed()) {
                                btn.click();
                                Thread.sleep(1000);
                                return;
                            }
                        } catch (Exception ex) {
                            continue;
                        }
                    }
                }
            } catch (Exception e) {
                // Модальное окно не найдено или уже закрыто
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }

    public String getFirstResultTitle() {
        if (!searchResults.isEmpty()) {
            wait.until(d -> searchResults.get(0).isDisplayed());
            return searchResults.get(0).getText();
        }
        return "";
    }

    public boolean isEmptyMessageDisplayed() {
        try {
            wait.until(d -> emptyMessage.isDisplayed());
            return emptyMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

