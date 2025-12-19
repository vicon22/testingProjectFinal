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
            
            boolean resultsListVisible = false;
            boolean emptyMessageVisible = false;
            
            try {
                resultsListVisible = resultsList.isDisplayed();
            } catch (Exception e) {
                // Игнорируем
            }
            
            try {
                emptyMessageVisible = emptyMessage.isDisplayed();
            } catch (Exception e) {
                // Игнорируем
            }
            
            return resultsListVisible || emptyMessageVisible;
        } catch (Exception e) {
            return false;
        }
    }

    public int getResultsCount() {
        try {
            wait.until(d -> resultsList.isDisplayed() || emptyMessage.isDisplayed());
            
            int count = searchResults.size();
            
            try {
                java.util.List<WebElement> directResults = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                int directCount = directResults.size();
                
                if (count != directCount) {
                    count = directCount;
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            return count;
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstResult() {
        try {
            WebElement firstResult = null;

            if (searchResults.size() > 0) {
                try {
                    wait.until(d -> searchResults.get(0).isDisplayed());
                    firstResult = searchResults.get(0);
                    firstResult.click();
                } catch (Exception e) {
                    firstResult = null;
                }
            }

            if (firstResult == null) {
                try {
                    java.util.List<WebElement> results = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                    if (!results.isEmpty()) {
                        firstResult = results.get(0);
                        firstResult.click();
                    }
                } catch (Exception e) {
                    // Игнорируем
                }
            }
            
            if (firstResult == null) {
                throw new RuntimeException("Не удалось найти первый результат для клика");
            }
            
            Thread.sleep(3000);
            closeWikipediaGamesModal();
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при клике на первый результат: " + e.getMessage(), e);
        }
    }
    
    private void closeWikipediaGamesModal() {
        try {
            Thread.sleep(1000);
            
            try {
                WebElement modalTitle = driver.findElement(org.openqa.selenium.By.xpath(
                    "//*[contains(@text, 'Wikipedia games') or contains(@text, 'Introducing Wikipedia games')]"));
                
                if (modalTitle != null && modalTitle.isDisplayed()) {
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
                // Игнорируем
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }

    public String getFirstResultTitle() {
        try {
            String title = null;

            if (searchResults.size() > 0) {
                try {
                    wait.until(d -> searchResults.get(0).isDisplayed());
                    title = searchResults.get(0).getText();
                    if (title != null && !title.trim().isEmpty()) {
                        return title.trim();
                    }
                } catch (Exception e) {
                    // Продолжаем
                }
            }

            try {
                java.util.List<WebElement> results = driver.findElements(org.openqa.selenium.By.id("org.wikipedia:id/page_list_item_title"));
                
                if (!results.isEmpty()) {
                    WebElement firstResult = results.get(0);
                    if (firstResult.isDisplayed()) {
                        title = firstResult.getText();
                        if (title != null && !title.trim().isEmpty()) {
                            return title.trim();
                        }
                    }
                }
            } catch (Exception e) {
                // Игнорируем
            }
            
            return "";
            
        } catch (Exception e) {
            return "";
        }
    }
}

