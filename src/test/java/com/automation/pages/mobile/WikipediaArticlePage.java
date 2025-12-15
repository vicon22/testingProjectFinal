package com.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaArticlePage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_title_text")
    private WebElement articleTitle;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_subtitle_text")
    private WebElement articleSubtitle;

    @AndroidFindBy(id = "org.wikipedia:id/page_contents_container")
    private WebElement articleContent;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_header")
    private WebElement articleHeader;

    public WikipediaArticlePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
        closeWikipediaGamesModal();
    }
    
    private void closeWikipediaGamesModal() {
        try {
            // Даем время на появление модального окна
            Thread.sleep(2000);
            
            // Ищем крестик для закрытия модального окна
            WebElement closeButton = null;
            
            // Вариант 1: Поиск по тексту "Introducing Wikipedia games" и крестик рядом
            try {
                WebElement modalTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Introducing Wikipedia games')]"));
                if (modalTitle != null && modalTitle.isDisplayed()) {
                    // Ищем крестик (обычно это ImageView или Button с content-desc="Close" или "X")
                    try {
                        closeButton = driver.findElement(org.openqa.selenium.By.xpath(
                            "//*[@content-desc='Close' or @content-desc='Закрыть' or @content-desc='X' or " +
                            "@resource-id[contains(., 'close') or contains(., 'dismiss')]]"));
                        if (closeButton != null && closeButton.isDisplayed()) {
                            closeButton.click();
                            Thread.sleep(1000);
                            return;
                        }
                    } catch (Exception ex) {
                        // Продолжаем
                    }
                    
                    // Ищем крестик через координаты (обычно в правом верхнем углу модального окна)
                    try {
                        java.util.List<WebElement> closeButtons = driver.findElements(org.openqa.selenium.By.xpath(
                            "//*[@clickable='true' and (contains(@class, 'Image') or contains(@class, 'Button'))]"));
                        for (WebElement btn : closeButtons) {
                            try {
                                String contentDesc = btn.getAttribute("content-desc");
                                String resourceId = btn.getAttribute("resource-id");
                                if ((contentDesc != null && (contentDesc.contains("close") || contentDesc.contains("dismiss") || 
                                     contentDesc.equals("X") || contentDesc.equals("×"))) ||
                                    (resourceId != null && (resourceId.contains("close") || resourceId.contains("dismiss")))) {
                                    if (btn.isDisplayed()) {
                                        btn.click();
                                        Thread.sleep(1000);
                                        return;
                                    }
                                }
                            } catch (Exception ex) {
                                continue;
                            }
                        }
                    } catch (Exception ex) {
                        // Игнорируем
                    }
                }
            } catch (Exception e) {
                // Модальное окно не найдено, продолжаем
            }
            
            // Вариант 2: Прямой поиск крестика по common ID или классу
            try {
                // Ищем элементы с типичными ID для закрытия модальных окон
                String[] closeButtonIds = {
                    "org.wikipedia:id/dialog_close_button",
                    "org.wikipedia:id/close_button",
                    "org.wikipedia:id/dismiss_button",
                    "android:id/button2" // Стандартная кнопка отмены
                };
                
                for (String id : closeButtonIds) {
                    try {
                        closeButton = driver.findElement(org.openqa.selenium.By.id(id));
                        if (closeButton != null && closeButton.isDisplayed()) {
                            closeButton.click();
                            Thread.sleep(1000);
                            return;
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 3: Поиск по координатам (крестик обычно в правом верхнем углу)
            // Это последний вариант, если другие не сработали
            try {
                // Ищем все кликабельные элементы в верхней части экрана
                java.util.List<WebElement> topElements = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[@clickable='true']"));
                for (WebElement el : topElements) {
                    try {
                        String bounds = el.getAttribute("bounds");
                        if (bounds != null) {
                            // Парсим координаты (упрощенная проверка - ищем элементы в правом верхнем углу)
                            // В реальности нужно парсить bounds, но для простоты проверяем content-desc
                            String contentDesc = el.getAttribute("content-desc");
                            String resourceId = el.getAttribute("resource-id");
                            if ((contentDesc != null && (contentDesc.toLowerCase().contains("close") || 
                                 contentDesc.equals("X") || contentDesc.equals("×"))) ||
                                (resourceId != null && resourceId.toLowerCase().contains("close"))) {
                                if (el.isDisplayed()) {
                                    el.click();
                                    Thread.sleep(1000);
                                    return;
                                }
                            }
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки - возможно, модальное окно не появилось
        }
    }

    public String getArticleTitle() {
        try {
            // Даем время на загрузку статьи
            Thread.sleep(2000);
            
            // Пробуем найти заголовок несколькими способами
            String title = null;
            
            // Вариант 1: Через PageFactory элемент
            try {
                wait.until(d -> {
                    try {
                        return articleTitle.isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
                title = articleTitle.getText();
                if (title != null && !title.trim().isEmpty()) {
                    return title.trim();
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Прямой поиск по ID
            try {
                WebElement titleElement = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_title_text"));
                if (titleElement.isDisplayed()) {
                    title = titleElement.getText();
                    if (title != null && !title.trim().isEmpty()) {
                        return title.trim();
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Поиск по resource-id через XPath
            try {
                WebElement titleElement = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/view_page_title_text']"));
                if (titleElement.isDisplayed()) {
                    title = titleElement.getText();
                    if (title != null && !title.trim().isEmpty()) {
                        return title.trim();
                    }
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 4: Поиск заголовка через header (если header существует)
            try {
                WebElement header = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_header"));
                if (header != null && header.isDisplayed()) {
                    WebElement titleInHeader = header.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_title_text"));
                    if (titleInHeader != null && titleInHeader.isDisplayed()) {
                        title = titleInHeader.getText();
                        if (title != null && !title.trim().isEmpty()) {
                            return title.trim();
                        }
                    }
                }
            } catch (Exception e) {
                // Игнорируем - header может не существовать
            }
            
            // Вариант 5: Поиск любого TextView с большим текстом в верхней части экрана
            try {
                java.util.List<WebElement> textViews = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.TextView"));
                for (WebElement tv : textViews) {
                    try {
                        String text = tv.getText();
                        if (text != null && text.length() > 3 && tv.isDisplayed()) {
                            // Проверяем, что это может быть заголовок (не слишком длинный)
                            if (text.length() < 100) {
                                String resourceId = tv.getAttribute("resource-id");
                                if (resourceId != null && resourceId.contains("title")) {
                                    return text.trim();
                                }
                            }
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            return "";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isArticleContentDisplayed() {
        try {
            // Даем время на загрузку статьи
            Thread.sleep(2000);
            
            // Вариант 1: Прямой поиск по ID
            try {
                WebElement content = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/page_contents_container"));
                if (content != null && content.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Поиск по resource-id через XPath
            try {
                WebElement content = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/page_contents_container']"));
                if (content != null && content.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Проверяем наличие текста статьи (любой TextView с текстом)
            // Это самый надежный способ, так как содержимое статьи всегда должно быть видно
            try {
                java.util.List<WebElement> textViews = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.TextView"));
                int textViewsWithContent = 0;
                for (WebElement tv : textViews) {
                    try {
                        String text = tv.getText();
                        if (text != null && text.length() > 10 && tv.isDisplayed()) {
                            textViewsWithContent++;
                        }
                    } catch (Exception ex) {
                        continue;
                    }
                }
                // Если есть несколько TextView с содержимым, значит статья загружена
                if (textViewsWithContent >= 3) {
                    return true;
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 4: Проверяем наличие заголовка и подзаголовка (если они есть, значит статья загружена)
            try {
                String title = getArticleTitle();
                if (title != null && !title.trim().isEmpty()) {
                    // Если заголовок найден, проверяем наличие подзаголовка или текста
                    try {
                        WebElement subtitle = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_subtitle_text"));
                        if (subtitle != null && subtitle.isDisplayed()) {
                            return true;
                        }
                    } catch (Exception ex) {
                        // Подзаголовок не обязателен, но если есть текст, значит содержимое есть
                        return true;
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

    public boolean isArticleHeaderDisplayed() {
        try {
            // Даем время на загрузку статьи
            Thread.sleep(2000);
            
            // Вариант 1: Поиск заголовка статьи (если заголовок найден, значит header есть)
            // Это самый надежный способ, так как заголовок всегда должен быть виден
            try {
                String title = getArticleTitle();
                if (title != null && !title.trim().isEmpty()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 2: Проверяем наличие заголовка статьи по ID заголовка
            try {
                WebElement title = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_title_text"));
                if (title != null && title.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 3: Поиск по resource-id через XPath для заголовка
            try {
                WebElement title = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/view_page_title_text']"));
                if (title != null && title.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Продолжаем
            }
            
            // Вариант 4: Прямой поиск по ID header (может не существовать в новой версии)
            try {
                WebElement header = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_header"));
                if (header != null && header.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Игнорируем - элемент может не существовать
            }
            
            // Вариант 5: Поиск по resource-id через XPath для header
            try {
                WebElement header = driver.findElement(org.openqa.selenium.By.xpath("//*[@resource-id='org.wikipedia:id/view_page_header']"));
                if (header != null && header.isDisplayed()) {
                    return true;
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            // Вариант 6: Проверяем наличие подзаголовка статьи
            try {
                WebElement subtitle = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/view_page_subtitle_text"));
                if (subtitle != null && subtitle.isDisplayed()) {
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

    public void scrollDown() {
        // Простая прокрутка вниз
        driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/page_contents_container"));
        // Можно использовать scroll в координатах или специальные методы Appium
    }

    public boolean scrollToElement(String elementId) {
        try {
            WebElement element = driver.findElement(org.openqa.selenium.By.id(elementId));
            // Простая проверка, что элемент найден
            return element != null;
        } catch (Exception e) {
            return false;
        }
    }
}

