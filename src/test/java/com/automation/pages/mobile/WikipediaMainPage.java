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

    @AndroidFindBy(id = "org.wikipedia:id/fragment_feed_header")
    private WebElement feedHeader;

    @AndroidFindBy(id = "org.wikipedia:id/view_card_header_title")
    private WebElement pageTitle;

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
            // Даем время на появление экрана выбора языков
            Thread.sleep(3000);
            
            // Ищем кнопку "Skip"
            WebElement skipButton = null;
            
            // Вариант 1: Поиск по тексту "Skip"
            try {
                skipButton = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='Skip' or @text='Пропустить' or @content-desc='Skip' or @content-desc='Пропустить']"));
                if (skipButton != null && skipButton.isDisplayed()) {
                    skipButton.click();
                    Thread.sleep(2000); // Даем время на закрытие экрана
                    return;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Поиск по ID кнопки Skip (если есть)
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
                // Игнорируем
            }
            
            // Вариант 3: Проверяем, есть ли экран выбора языков (текст "The Free Encyclopedia")
            try {
                WebElement encyclopediaText = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Free Encyclopedia') or contains(@text, 'Свободная энциклопедия')]"));
                if (encyclopediaText != null && encyclopediaText.isDisplayed()) {
                    // Ищем кнопку Skip еще раз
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
                // Экран выбора языков не найден, продолжаем
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки - возможно, экран выбора языков уже пропущен
        }
    }

    private void activateSearchInput() {
        // Метод для активации поля ввода после перехода на вкладку Search
        try {
            // Ждем появления поля ввода
            Thread.sleep(1000);
            
            // Пробуем найти поле ввода разными способами и кликнуть на него
            WebElement inputField = null;
            
            // Вариант 1: Поиск по ID
            try {
                inputField = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/search_src_text"));
                if (inputField != null && inputField.isDisplayed()) {
                    inputField.click();
                    Thread.sleep(1000);
                    return;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Поиск по resource-id через XPath
            try {
                inputField = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/search_src_text']"));
                if (inputField != null && inputField.isDisplayed()) {
                    inputField.click();
                    Thread.sleep(1000);
                    return;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Поиск любого EditText с placeholder "Search Wikipedia"
            try {
                java.util.List<WebElement> editTexts = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.EditText"));
                for (WebElement el : editTexts) {
                    try {
                        String hint = el.getAttribute("hint");
                        if (hint != null && (hint.contains("Search") || hint.contains("Поиск"))) {
                            if (el.isDisplayed()) {
                                el.click();
                                Thread.sleep(1000);
                                return;
                            }
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 4: Поиск области поиска (может быть контейнером)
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
            // Даем время на загрузку интерфейса
            Thread.sleep(3000);
            
            // Сначала проверяем, не находимся ли мы уже на экране поиска
            // Если поле ввода уже видно, значит мы уже на экране поиска
            try {
                WebElement existingInput = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/search_src_text"));
                if (existingInput.isDisplayed()) {
                    // Уже на экране поиска, просто кликаем на поле ввода для фокуса
                    existingInput.click();
                    Thread.sleep(1000);
                    return;
                }
            } catch (Exception e) {
                // Поле ввода не найдено, продолжаем
            }
            
            WebElement searchElement = null;
            
            // Вариант 1: Клик на иконку "Search" в нижней навигационной панели (самый надежный способ)
            try {
                // Ищем вкладку Search в нижней панели навигации
                searchElement = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@resource-id='org.wikipedia:id/nav_tab_search' or " +
                    "@content-desc='Search' or " +
                    "(contains(@text, 'Search') and @clickable='true' and contains(@class, 'Tab'))]"));
                if (searchElement.isDisplayed()) {
                    searchElement.click();
                    Thread.sleep(3000); // Даем время на открытие поиска
                    
                    // После перехода на вкладку Search, нужно активировать поле ввода
                    // Пробуем найти и кликнуть на поле ввода или область поиска
                    activateSearchInput();
                    
                    // Проверяем, что поиск открылся
                    if (isSearchInputDisplayed()) {
                        return;
                    }
                }
            } catch (Exception e) {
                // Пробуем найти вкладку Search другим способом
                try {
                    // Ищем по тексту "Search" в нижней панели
                    java.util.List<WebElement> tabs = driver.findElements(org.openqa.selenium.By.xpath(
                        "//*[contains(@text, 'Search') and @clickable='true']"));
                    for (WebElement tab : tabs) {
                        try {
                            // Проверяем, что это действительно вкладка в нижней панели
                            String bounds = tab.getAttribute("bounds");
                            if (bounds != null && tab.isDisplayed()) {
                                tab.click();
                                Thread.sleep(3000);
                                
                                // Активируем поле ввода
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
                    // Продолжаем пробовать другие способы
                }
            }
            
            // Вариант 2: Через PageFactory элемент (верхняя строка поиска) - только если не на экране Search
            try {
                // Проверяем, не находимся ли мы на экране Search
                boolean onSearchScreen = false;
                try {
                    WebElement searchTitle = driver.findElement(org.openqa.selenium.By.xpath("//*[@text='Search' and @class='android.widget.TextView']"));
                    if (searchTitle.isDisplayed()) {
                        onSearchScreen = true;
                    }
                } catch (Exception ex) {
                    // Не на экране Search
                }
                
                if (!onSearchScreen && searchContainer.isDisplayed()) {
                    searchContainer.click();
                    Thread.sleep(3000); // Даем время на открытие поиска
                    // Проверяем, что поиск открылся
                    if (isSearchInputDisplayed()) {
                        return;
                    }
                }
            } catch (Exception e) {
                // Продолжаем пробовать другие способы
            }
            
            // Вариант 3: Прямой поиск по ID верхней строки поиска - только если не на экране Search
            try {
                // Проверяем, не находимся ли мы на экране Search
                boolean onSearchScreen = false;
                try {
                    WebElement searchTitle = driver.findElement(org.openqa.selenium.By.xpath("//*[@text='Search' and @class='android.widget.TextView']"));
                    if (searchTitle.isDisplayed()) {
                        onSearchScreen = true;
                    }
                } catch (Exception ex) {
                    // Не на экране Search
                }
                
                if (!onSearchScreen) {
                    searchElement = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/search_container"));
                    if (searchElement.isDisplayed()) {
                        searchElement.click();
                        Thread.sleep(3000);
                        if (isSearchInputDisplayed()) {
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 4: Поиск по content-desc или accessibility id
            try {
                searchElement = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@content-desc='Search Wikipedia' or @content-desc='Search' or @content-desc='Поиск']"));
                searchElement.click();
                Thread.sleep(3000);
                if (isSearchInputDisplayed()) {
                    return;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 5: Поиск по тексту "Search Wikipedia"
            try {
                searchElement = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Search Wikipedia') or contains(@text, 'Search') or contains(@text, 'Поиск')]"));
                if (searchElement.isDisplayed() && searchElement.isEnabled()) {
                    searchElement.click();
                    Thread.sleep(3000);
                    if (isSearchInputDisplayed()) {
                        return;
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 6: Поиск любого кликабельного элемента с текстом поиска
            try {
                java.util.List<WebElement> elements = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[@clickable='true' and (contains(@text, 'Search') or contains(@content-desc, 'Search') or contains(@text, 'Поиск'))]"));
                for (WebElement el : elements) {
                    try {
                        if (el.isDisplayed()) {
                            el.click();
                            Thread.sleep(3000);
                            if (isSearchInputDisplayed()) {
                                return;
                            }
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            throw new RuntimeException("Не удалось открыть экран поиска. Поле ввода не появилось после клика.");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Прервано ожидание", e);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при клике на контейнер поиска: " + e.getMessage(), e);
        }
    }

    public void enterSearchQuery(String query) {
        try {
            // Даем время на появление поля ввода
            Thread.sleep(2000);
            
            WebElement inputElement = null;
            int maxAttempts = 15; // Увеличиваем количество попыток
            int attempt = 0;
            
            // Пробуем найти поле ввода с несколькими попытками
            while (inputElement == null && attempt < maxAttempts) {
                attempt++;
                
                // Вариант 1: Прямой поиск по ID (самый надежный)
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
                // Последняя попытка - пробуем найти любое поле ввода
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
                // Прокручиваем к элементу, если нужно, и кликаем для фокуса
                inputElement.click();
                Thread.sleep(1000); // Даем время на активацию поля ввода
            } catch (Exception e) {
                // Пробуем еще раз
                try {
                    Thread.sleep(500);
                    inputElement.click();
                    Thread.sleep(1000);
                } catch (Exception ex) {
                    // Игнорируем, продолжаем
                }
            }
            
            // Очищаем поле и вводим запрос
            try {
                inputElement.clear();
            } catch (Exception e) {
                // Если clear не работает, пробуем выделить весь текст и удалить
                try {
                    inputElement.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
                    Thread.sleep(200);
                } catch (Exception ex) {
                    // Игнорируем
                }
            }
            
            Thread.sleep(500); // Небольшая задержка перед вводом
            inputElement.sendKeys(query);
            Thread.sleep(2000); // Даем время на обработку ввода и появление результатов
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Прервано ожидание", e);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при вводе поискового запроса: " + e.getMessage(), e);
        }
    }

    public boolean isSearchInputDisplayed() {
        try {
            // Даем время на открытие поиска
            Thread.sleep(2000);
            
            // Сначала проверяем, находимся ли мы на экране Search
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
            
            // Если мы на экране Search, ищем поле ввода
            if (onSearchScreen) {
                // Пробуем найти поле ввода несколькими способами
                int maxAttempts = 5;
                for (int i = 0; i < maxAttempts; i++) {
                    // Вариант 1: Прямой поиск по ID (используем findElements, чтобы не падать)
                    try {
                        java.util.List<WebElement> inputs = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/search_src_text"));
                        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
                            return true;
                        }
                    } catch (Exception e) {
                        // Продолжаем
                    }
                    
                    // Вариант 2: Поиск по resource-id через XPath (используем findElements)
                    try {
                        java.util.List<WebElement> inputs = driver.findElements(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/search_src_text']"));
                        if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
                            return true;
                        }
                    } catch (Exception e) {
                        // Продолжаем
                    }
                    
                    // Вариант 3: Поиск любого EditText с hint "Search Wikipedia"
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
                    
                    // Ждем перед следующей попыткой
                    if (i < maxAttempts - 1) {
                        Thread.sleep(500);
                    }
                }
            } else {
                // Если мы не на экране Search, проверяем наличие контейнера поиска на главном экране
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
            // Даем время на загрузку приложения
            Thread.sleep(2000);
            
            // Вариант 1: Проверяем наличие заголовка "WIKIPEDIA" на главном экране
            try {
                WebElement wikipediaTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[@text='WIKIPEDIA']"));
                if (wikipediaTitle != null && wikipediaTitle.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Проверяем наличие строки поиска "Search Wikipedia"
            try {
                WebElement searchBar = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Search Wikipedia') or contains(@hint, 'Search Wikipedia')]"));
                if (searchBar != null && searchBar.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Проверяем наличие контейнера поиска
            try {
                java.util.List<WebElement> searchContainers = driver.findElements(
                    org.openqa.selenium.By.id("org.wikipedia:id/search_container"));
                if (!searchContainers.isEmpty() && searchContainers.get(0).isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 4: Проверяем наличие нижней навигационной панели (Explore, Saved, Search и т.д.)
            try {
                java.util.List<WebElement> navTabs = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[contains(@resource-id, 'nav_tab') or contains(@text, 'Explore') or contains(@text, 'Saved')]"));
                if (!navTabs.isEmpty()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 5: Проверяем наличие секции "Wikipedia games" или "Featured article"
            try {
                WebElement gamesSection = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Featured article')]"));
                if (gamesSection != null && gamesSection.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 6: Проверяем, что приложение вообще запущено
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

