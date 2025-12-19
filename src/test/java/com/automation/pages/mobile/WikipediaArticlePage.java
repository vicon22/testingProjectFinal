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

    public WikipediaArticlePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        // Закрываем модальное окно "Introducing Wikipedia games", если оно появилось
        closeWikipediaGamesModal();
    }
    
    private void closeWikipediaGamesModal() {
        try {
            Thread.sleep(2000);

            WebElement closeButton = null;

            try {
                WebElement modalTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Introducing Wikipedia games')]"));
                if (modalTitle != null && modalTitle.isDisplayed()) {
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

            try {
                String[] closeButtonIds = {
                    "org.wikipedia:id/dialog_close_button",
                    "org.wikipedia:id/close_button",
                    "org.wikipedia:id/dismiss_button",
                    "android:id/button2"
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

            try {
                java.util.List<WebElement> topElements = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[@clickable='true']"));
                for (WebElement el : topElements) {
                    try {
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
            // Игнорируем ошибки
        }
    }

    public String getArticleTitle() {
        try {
            Thread.sleep(2000);
            
            try {
                java.util.List<WebElement> textViews = driver.findElements(org.openqa.selenium.By.xpath("//android.widget.TextView"));
                
                for (WebElement tv : textViews) {
                    try {
                        String text = tv.getText();
                        if (text != null && text.length() > 3 && tv.isDisplayed()) {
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
            Thread.sleep(2000);
            
            try {
                WebElement content = driver.findElement(org.openqa.selenium.By.id("org.wikipedia:id/page_contents_container"));
                if (content != null && content.isDisplayed()) {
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

    public boolean isArticleHeaderDisplayed() {
        try {
            Thread.sleep(2000);
            String title = getArticleTitle();
            if (title != null && !title.trim().isEmpty()) {
                return true;
            }
            
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}

