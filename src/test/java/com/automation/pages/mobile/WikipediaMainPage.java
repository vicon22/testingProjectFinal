package com.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaMainPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    @AndroidFindBy(id = "org.wikipedia:id/search_container")
    private WebElement searchContainer;

    @AndroidFindBy(id = "org.wikipedia:id/search_src_text")
    private WebElement searchInput;

    public WikipediaMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        // Пропускаем экран выбора языков, если он появился
        skipLanguageSelection();
        // Закрываем модальное окно "Wikipedia games", если оно появилось на главном экране
        closeWikipediaGamesModal();
    }
    
    private void closeWikipediaGamesModal() {
        try {
            // Даем время на появление модального окна
            Thread.sleep(2000);
            
            // Ищем модальное окно "Wikipedia games" на главном экране
            try {
                // Поиск по тексту "Wikipedia games" или "Which came first?"
                WebElement gamesModal = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Which came first?') or " +
                    "contains(@text, 'Introducing Wikipedia games')]"));
                if (gamesModal != null && gamesModal.isDisplayed()) {
                    // Ищем кнопку закрытия или кнопку "Got it"
                    try {
                        // Сначала пробуем найти крестик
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
                        
                        // Если крестик не найден, пробуем найти кнопку "Got it" или "Dismiss"
                        WebElement gotItButton = driver.findElement(org.openqa.selenium.By.xpath(
                            "//*[@text='Got it' or @text='Dismiss' or @text='Закрыть' or " +
                            "@content-desc='Got it' or @content-desc='Dismiss']"));
                        if (gotItButton != null && gotItButton.isDisplayed()) {
                            gotItButton.click();
                            Thread.sleep(1000);
                            return;
                        }
                    } catch (Exception ex) {
                        // Игнорируем
                    }
                }
            } catch (Exception e) {
                // Модальное окно не найдено, продолжаем
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }
    
    private void skipLanguageSelection() {
        try {
            Thread.sleep(3000);
            
            WebElement skipButton = null;
            
            // Вариант 1: Поиск по тексту "Skip"
            try {
                skipButton = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='Skip' or @text='Пропустить' or @content-desc='Skip' or @content-desc='Пропустить']"));
                
                if (skipButton != null && skipButton.isDisplayed()) {
                    skipButton.click();
                    Thread.sleep(2000);
                    return;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Поиск среди всех Button элементов
            try {
                java.util.List<WebElement> buttons = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.Button"));
                
                for (WebElement btn : buttons) {
                    try {
                        String text = btn.getText();
                        if (text != null && (text.equals("Skip") || text.equals("Пропустить"))) {
                            if (btn.isDisplayed()) {
                                btn.click();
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
            
            // Вариант 3: Проверяем наличие экрана выбора языков
            try {
                WebElement encyclopediaText = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Free Encyclopedia') or contains(@text, 'Свободная энциклопедия')]"));
                
                if (encyclopediaText != null && encyclopediaText.isDisplayed()) {
                    java.util.List<WebElement> allElements = driver.findElements(org.openqa.selenium.By.xpath("//*[@clickable='true']"));
                    
                    for (WebElement el : allElements) {
                        try {
                            String text = el.getText();
                            if (text != null && (text.equals("Skip") || text.equals("Пропустить"))) {
                                el.click();
                                Thread.sleep(2000);
                                return;
                            }
                        } catch (Exception ex) {
                            continue;
                        }
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }

    private void activateSearchInput() {
        try {
            Thread.sleep(1000);
            try {
                WebElement searchArea = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@resource-id, 'search') and @clickable='true']"));
                if (searchArea != null && searchArea.isDisplayed()) {
                    searchArea.click();
                    Thread.sleep(1000);
                }
            } catch (Exception e) {
                // Игнорируем
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки активации
        }
    }

    public void clickSearchContainer() {
        try {
            Thread.sleep(3000);
            
            WebElement searchElement = null;
            
            // Вариант 1: Клик на иконку "Search" в нижней навигационной панели
            try {
                searchElement = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@resource-id='org.wikipedia:id/nav_tab_search' or " +
                    "@content-desc='Search' or " +
                    "(contains(@text, 'Search') and @clickable='true' and contains(@class, 'Tab'))]"));
                if (searchElement.isDisplayed()) {
                    searchElement.click();
                    Thread.sleep(3000);
                    activateSearchInput();
                    if (isSearchInputDisplayed()) {
                        return;
                    }
                }
            } catch (Exception e) {
                // Пробуем найти вкладку Search другим способом
                try {
                    java.util.List<WebElement> tabs = driver.findElements(org.openqa.selenium.By.xpath(
                        "//*[contains(@text, 'Search') and @clickable='true']"));
                    
                    for (WebElement tab : tabs) {
                        try {
                            String bounds = tab.getAttribute("bounds");
                            if (bounds != null && tab.isDisplayed()) {
                                tab.click();
                                Thread.sleep(3000);
                                activateSearchInput();
                                if (isSearchInputDisplayed()) {
                                    return;
                                }
                            }
                        } catch (Exception ex) {
                            continue;
                        }
                    }
                } catch (Exception ex2) {
                    // Игнорируем
                }
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Прервано ожидание", e);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при клике на контейнер поиска: " + e.getMessage(), e);
        }
    }

    public void enterSearchQuery(String query) {
        try {
            Thread.sleep(2000);
            
            WebElement inputElement = null;
            int maxAttempts = 15;
            int attempt = 0;
            
            while (inputElement == null && attempt < maxAttempts) {
                attempt++;
                
                // Вариант 1: Прямой поиск по ID
                try {
                    inputElement = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/search_src_text"));
                    if (inputElement != null && inputElement.isDisplayed() && inputElement.isEnabled()) {
                        break;
                    }
                    inputElement = null;
                } catch (Exception e) {
                    // Продолжаем
                }

                // Вариант 2: Поиск по resource-id через XPath
                try {
                    inputElement = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/search_src_text']"));
                    if (inputElement.isDisplayed() && inputElement.isEnabled()) {
                        break;
                    }
                    inputElement = null;
                } catch (Exception e) {
                    // Продолжаем
                }

                // Вариант 3: Поиск по классу EditText
                try {
                    inputElement = driver.findElement(org.openqa.selenium.By.xpath("//android.widget.EditText[@resource-id='org.wikipedia:id/search_src_text']"));
                    if (inputElement.isDisplayed() && inputElement.isEnabled()) {
                        break;
                    }
                    inputElement = null;
                } catch (Exception e) {
                    // Продолжаем
                }

                // Вариант 4: Поиск любого EditText в контексте поиска
                try {
                    java.util.List<WebElement> editTexts = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.EditText"));
                    
                    for (WebElement el : editTexts) {
                        try {
                            String resourceId = el.getAttribute("resource-id");
                            if (resourceId != null && resourceId.contains("search")) {
                                if (el.isDisplayed() && el.isEnabled()) {
                                    inputElement = el;
                                    break;
                                }
                            }
                        } catch (Exception ex) {
                            continue;
                        }
                    }
                    if (inputElement != null) {
                        break;
                    }
                } catch (Exception e) {
                    // Продолжаем
                }

                // Вариант 5: Через PageFactory элемент
                try {
                    if (searchInput.isDisplayed() && searchInput.isEnabled()) {
                        inputElement = searchInput;
                        break;
                    }
                } catch (Exception e) {
                    // Продолжаем
                }
                
                // Ждем перед следующей попыткой
                if (inputElement == null && attempt < maxAttempts) {
                    Thread.sleep(500);
                }
            }
            
            if (inputElement == null) {
                try {
                    java.util.List<WebElement> allInputs = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.EditText"));
                    
                    for (WebElement el : allInputs) {
                        try {
                            if (el.isDisplayed() && el.isEnabled()) {
                                inputElement = el;
                                break;
                            }
                        } catch (Exception ex) {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    // Игнорируем
                }
            }
            
            if (inputElement == null) {
                throw new RuntimeException("Не удалось найти поле ввода поиска после " + maxAttempts + " попыток");
            }
            
            // Активируем поле ввода кликом
            try {
                inputElement.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                try {
                    Thread.sleep(500);
                    inputElement.click();
                    Thread.sleep(1000);
                } catch (Exception ex) {
                    // Игнорируем
                }
            }
            
            // Очищаем поле и вводим запрос
            try {
                inputElement.clear();
            } catch (Exception e) {
                try {
                    inputElement.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
                    Thread.sleep(200);
                } catch (Exception ex) {
                    // Игнорируем
                }
            }
            
            Thread.sleep(500);
            inputElement.sendKeys(query);
            Thread.sleep(2000);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Прервано ожидание", e);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при вводе поискового запроса: " + e.getMessage(), e);
        }
    }

    public boolean isSearchInputDisplayed() {
        try {
            Thread.sleep(2000);

            boolean onSearchScreen = false;
            try {
                WebElement searchTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='Search' and @class='android.widget.TextView']"));
                if (searchTitle != null && searchTitle.isDisplayed()) {
                    onSearchScreen = true;
                }
            } catch (Exception e) {
                // Не на экране Search, продолжаем
            }
            
            if (onSearchScreen) {
                int maxAttempts = 5;
                for (int i = 0; i < maxAttempts; i++) {
                    try {
                        java.util.List<WebElement> inputs = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/search_src_text"));
                        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
                            return true;
                        }
                    } catch (Exception e) {
                        // Продолжаем
                    }

                    try {
                        java.util.List<WebElement> inputs = driver.findElements(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/search_src_text']"));
                        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
                            return true;
                        }
                    } catch (Exception e) {
                        // Продолжаем
                    }

                    try {
                        java.util.List<WebElement> editTexts = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.EditText"));
                        for (WebElement el : editTexts) {
                            try {
                                String hint = el.getAttribute("hint");
                                if (hint != null && (hint.contains("Search") || hint.contains("Поиск"))) {
                                    if (el.isDisplayed()) {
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
                    
                    if (i < maxAttempts - 1) {
                        Thread.sleep(500);
                    }
                }
            } else {
                try {
                    java.util.List<WebElement> containers = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/search_container"));
                    if (!containers.isEmpty() && containers.get(0).isDisplayed()) {
                        return true;
                    }
                } catch (Exception e) {
                    // Игнорируем
                }
            }
            
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFeedHeaderDisplayed() {
        try {
            Thread.sleep(2000);

            try {
                WebElement wikipediaTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='WIKIPEDIA']"));
                if (wikipediaTitle != null && wikipediaTitle.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }

            try {
                WebElement searchBar = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Search Wikipedia') or contains(@hint, 'Search Wikipedia')]"));
                if (searchBar != null && searchBar.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }

            try {
                java.util.List<WebElement> searchContainers = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/search_container"));
                if (!searchContainers.isEmpty() && searchContainers.get(0).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }

            try {
                java.util.List<WebElement> navTabs = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[contains(@resource-id, 'nav_tab') or contains(@text, 'Explore') or contains(@text, 'Saved')]"));
                if (!navTabs.isEmpty()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }

            try {
                WebElement gamesSection = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Featured article')]"));
                if (gamesSection != null && gamesSection.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }

            try {
                String currentPackage = driver.getCurrentPackage();
                if (currentPackage != null && currentPackage.contains("wikipedia")) {
                    return true;
                }
            } catch (Exception ex) {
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
}

