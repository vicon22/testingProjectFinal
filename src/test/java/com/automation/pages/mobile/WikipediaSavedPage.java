package com.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikipediaSavedPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaSavedPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void openSaved() {
        try {
            Thread.sleep(2000);
            
            try {
                java.util.List<WebElement> savedTabs = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[@content-desc='Saved' or @content-desc='Сохранено' or " +
                    "(contains(@text, 'Saved') and @clickable='true') or " +
                    "(contains(@text, 'Сохранено') and @clickable='true')]"));
                
                for (WebElement savedTab : savedTabs) {
                    try {
                        if (savedTab.isDisplayed() && savedTab.isEnabled()) {
                            savedTab.click();
                            Thread.sleep(2000);
                            return;
                        }
                    } catch (Exception ex) {
                        // Продолжаем
                    }
                }
             } catch (Exception e) {
                // Игнорируем
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем
        }
    }

    public boolean isSavedPageDisplayed() {
        try {
            Thread.sleep(2000);

            try {
                WebElement wikipediaTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='WIKIPEDIA' or contains(@text, 'Search Wikipedia')]"));
                if (wikipediaTitle != null && wikipediaTitle.isDisplayed()) {
                    return false;
                }
            } catch (Exception e) {
                // Не на главном экране, продолжаем
            }

            try {
                List<WebElement> textViews = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.TextView"));
                
                for (WebElement tv : textViews) {
                    try {
                        String text = tv.getText();
                        if (text != null && (text.equals("Saved") || text.equals("Сохранено"))) {
                            if (tv.isDisplayed()) {
                                return true;
                            }
                        }
                    } catch (Exception ex) {
                        // Продолжаем
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            return false;
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public int getSavedItemsCount() {
        try {
            Thread.sleep(2000);
            
            List<WebElement> items = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
            return items.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean areSavedItemsDisplayed() {
        try {
            List<WebElement> items = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
            return !items.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstSavedItemTitle() {
        try {
            List<WebElement> items = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
            if (!items.isEmpty()) {
                return items.get(0).getText();
            }
        } catch (Exception e) {
            try {
                List<WebElement> containers = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/item_container"));
                if (!containers.isEmpty()) {
                    WebElement title = containers.get(0).findElement(
                            org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                    return title.getText();
                }
            } catch (Exception ex) {
                // Игнорируем
            }
        }
        return "";
    }

    public void clickFirstSavedItem() {
        try {
            List<WebElement> items = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/item_container"));
            if (!items.isEmpty()) {
                items.get(0).click();
                Thread.sleep(2000);
                closeWikipediaGamesModal();
            } else {
                List<WebElement> titles = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                if (!titles.isEmpty()) {
                    titles.get(0).click();
                    Thread.sleep(2000);
                    closeWikipediaGamesModal();
                }
            }
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }

    public boolean isEmptySavedMessageDisplayed() {
        try {
            List<WebElement> emptyTitleEls = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/empty_title"));
            if (!emptyTitleEls.isEmpty() && emptyTitleEls.get(0).isDisplayed()) {
                return true;
            }
            List<WebElement> emptyMsgs = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/empty_message"));
            if (!emptyMsgs.isEmpty() && emptyMsgs.get(0).isDisplayed()) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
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
}

