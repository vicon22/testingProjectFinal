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

    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_title")
    private List<WebElement> savedItems;

    @AndroidFindBy(id = "org.wikipedia:id/item_container")
    private List<WebElement> savedContainers;

    @AndroidFindBy(id = "org.wikipedia:id/saved_pages_list")
    private WebElement savedList;

    @AndroidFindBy(id = "org.wikipedia:id/empty_title")
    private WebElement emptyTitle;

    @AndroidFindBy(id = "org.wikipedia:id/empty_message")
    private WebElement emptyMessage;

    public WikipediaSavedPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void openSaved() {
        try {
            // Даем время на загрузку интерфейса
            Thread.sleep(2000);
            
            // Вариант 1: Через вкладку в нижней навигационной панели (самый надежный)
            try {
                java.util.List<WebElement> navButtons = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/nav_tab_saved"));
                for (WebElement navButton : navButtons) {
                    try {
                        if (navButton.isDisplayed() && navButton.isEnabled()) {
                            navButton.click();
                            Thread.sleep(2000);
                            return;
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Поиск по content-desc или тексту "Saved" в нижней панели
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
                        continue;
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2.1: Поиск всех вкладок в нижней панели и клик на ту, что содержит "Saved"
            try {
                java.util.List<WebElement> allTabs = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[@clickable='true' and (contains(@class, 'Tab') or contains(@resource-id, 'nav_tab'))]"));
                for (WebElement tab : allTabs) {
                    try {
                        String text = tab.getText();
                        String contentDesc = tab.getAttribute("content-desc");
                        if ((text != null && (text.contains("Saved") || text.contains("Сохранено"))) ||
                            (contentDesc != null && (contentDesc.contains("Saved") || contentDesc.contains("Сохранено")))) {
                            if (tab.isDisplayed() && tab.isEnabled()) {
                                tab.click();
                                Thread.sleep(2000);
                                return;
                            }
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Через меню (три точки)
            try {
                WebElement menuButton = driver.findElement(
                        org.openqa.selenium.By.id("org.wikipedia:id/menu_overflow_button"));
                if (menuButton.isDisplayed()) {
                    menuButton.click();
                    Thread.sleep(1000);
                    
                    // Ищем пункт меню "Saved" или "Сохранено"
                    WebElement savedMenuItem = driver.findElement(
                            org.openqa.selenium.By.xpath("//*[@text='Saved' or @text='Сохранено' or @content-desc='Saved' or @content-desc='Сохранено']"));
                    if (savedMenuItem.isDisplayed()) {
                        savedMenuItem.click();
                        Thread.sleep(2000);
                        return;
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 4: Поиск любого элемента с текстом "Saved" или "Сохранено"
            try {
                java.util.List<WebElement> savedElements = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[(contains(@text, 'Saved') or contains(@text, 'Сохранено') or " +
                    "contains(@content-desc, 'Saved') or contains(@content-desc, 'Сохранено')) and @clickable='true']"));
                for (WebElement el : savedElements) {
                    try {
                        if (el.isDisplayed()) {
                            el.click();
                            Thread.sleep(2000);
                            return;
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Если не удалось открыть сохраненные, просто возвращаемся
            System.out.println("Предупреждение: Не удалось найти способ открытия сохраненных статей. Возможно, они уже открыты.");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки - возможно, сохраненные уже открыты или приложение в другом состоянии
            System.out.println("Предупреждение: Ошибка при открытии сохраненных статей: " + e.getMessage());
        }
    }

    public boolean isSavedPageDisplayed() {
        try {
            // Даем время на загрузку страницы сохраненных
            Thread.sleep(2000);
            
            // Сначала проверяем, что мы не на главном экране (Explore)
            try {
                WebElement wikipediaTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='WIKIPEDIA' or contains(@text, 'Search Wikipedia')]"));
                if (wikipediaTitle != null && wikipediaTitle.isDisplayed()) {
                    // Мы на главном экране, не на сохраненных
                    return false;
                }
            } catch (Exception e) {
                // Не на главном экране, продолжаем проверку
            }
            
            // Вариант 1: Проверяем наличие списка сохраненных (используем findElements, чтобы не падать)
            try {
                List<WebElement> lists = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/saved_pages_list"));
                if (!lists.isEmpty() && lists.get(0).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Проверяем наличие элементов сохраненных (используем findElements)
            try {
                List<WebElement> items = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                if (!items.isEmpty()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Проверяем наличие заголовка "Saved" на странице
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
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 4: Проверяем наличие контейнеров сохраненных (используем findElements)
            try {
                List<WebElement> containers = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/item_container"));
                if (!containers.isEmpty()) {
                    return true;
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 5: Проверяем наличие сообщения о пустых сохраненных (используем findElements)
            try {
                List<WebElement> emptyTitleEls = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/empty_title"));
                if (!emptyTitleEls.isEmpty() && emptyTitleEls.get(0).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 6: Проверяем наличие сообщения о пустых сохраненных (другой ID, используем findElements)
            try {
                List<WebElement> emptyMsgs = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/empty_message"));
                if (!emptyMsgs.isEmpty() && emptyMsgs.get(0).isDisplayed()) {
                    return true;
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
            // Пробуем получить через контейнер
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
                // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
                closeWikipediaGamesModal();
            } else {
                // Пробуем кликнуть на заголовок
                List<WebElement> titles = driver.findElements(
                        org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                if (!titles.isEmpty()) {
                    titles.get(0).click();
                    Thread.sleep(2000);
                    // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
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

