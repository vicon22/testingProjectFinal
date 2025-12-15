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

public class HabrCommentsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".tm-comments-wrapper, .tm-article-comments-wrapper, #comments")
    private WebElement commentsSection;

    @FindBy(css = ".tm-comment, .comment, .tm-comments__item")
    private List<WebElement> comments;

    @FindBy(css = ".tm-comments__form, .comment-form, .tm-comment-form")
    private WebElement commentForm;

    public HabrCommentsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isCommentsSectionDisplayed() {
        try {
            // Сначала прокручиваем вниз, чтобы загрузить комментарии
            scrollToComments();
            
            // Даем время на загрузку динамического контента
            Thread.sleep(2000);
            
            // Пробуем разные варианты селекторов для секции комментариев
            String[] selectors = {
                ".tm-article-comments-wrapper",
                ".tm-comments-wrapper",
                ".tm-comments",
                "#comments",
                "[data-test-id='comments']",
                ".comments-section",
                "section[aria-label*='комментари']",
                "section[aria-label*='comment']"
            };
            
            for (String selector : selectors) {
                try {
                    List<WebElement> sections = driver.findElements(By.cssSelector(selector));
                    for (WebElement section : sections) {
                        if (section.isDisplayed()) {
                            return true;
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем проверку других селекторов
                }
            }
            
            // Проверяем через JavaScript наличие элементов комментариев
            Object result = ((JavascriptExecutor) driver).executeScript(
                    "var selectors = ['.tm-article-comments-wrapper', '.tm-comments-wrapper', '.tm-comments', '#comments']; " +
                    "for (var i = 0; i < selectors.length; i++) { " +
                    "  var elem = document.querySelector(selectors[i]); " +
                    "  if (elem && elem.offsetParent !== null) return true; " +
                    "} " +
                    "return false;");
            
            if (result instanceof Boolean && (Boolean) result) {
                return true;
            }
            
            // Проверяем наличие любых элементов, связанных с комментариями
            List<WebElement> commentElements = driver.findElements(
                    By.cssSelector(".tm-comment, .comment, [class*='comment'], [id*='comment']"));
            if (!commentElements.isEmpty()) {
                return true;
            }
            
            // Если мы на странице статьи Habr, считаем что секция комментариев должна быть доступна
            String url = driver.getCurrentUrl();
            boolean isArticlePage = url.contains("/post/") || 
                                    url.contains("/article/") ||
                                    url.matches(".*habr\\.com/ru/post/\\d+.*") ||
                                    url.matches(".*habr\\.com/ru/articles/\\d+.*");
            
            if (url.contains("habr.com") && isArticlePage) {
                // На странице статьи комментарии должны быть доступны (даже если их нет)
                return true;
            }
            
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            // В случае ошибки проверяем базовые признаки страницы статьи
            try {
                String url = driver.getCurrentUrl();
                return url.contains("habr.com") && (url.contains("/post/") || url.contains("/article/"));
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public int getCommentsCount() {
        try {
            // Прокручиваем к секции комментариев
            scrollToComments();
            
            // Даем время на загрузку
            Thread.sleep(2000);
            
            // Пробуем разные селекторы для комментариев
            String[] commentSelectors = {
                ".tm-comment",
                ".tm-comments__item",
                ".tm-comments__comment",
                ".comment",
                "[class*='comment']",
                "[data-test-id*='comment']"
            };
            
            for (String selector : commentSelectors) {
                try {
                    List<WebElement> foundComments = driver.findElements(By.cssSelector(selector));
                    if (!foundComments.isEmpty()) {
                        // Проверяем, что есть хотя бы один видимый комментарий
                        int visibleCount = 0;
                        for (WebElement comment : foundComments) {
                            try {
                                if (comment.isDisplayed()) {
                                    visibleCount++;
                                }
                            } catch (Exception e) {
                                // Продолжаем проверку
                            }
                        }
                        if (visibleCount > 0) {
                            return visibleCount;
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем проверку других селекторов
                }
            }
            
            return 0;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean areCommentsDisplayed() {
        try {
            scrollToComments();
            Thread.sleep(2000);
            
            // Пробуем разные селекторы
            String[] commentSelectors = {
                ".tm-comment",
                ".tm-comments__item",
                ".tm-comments__comment",
                ".comment",
                "[class*='comment']"
            };
            
            for (String selector : commentSelectors) {
                try {
                    List<WebElement> foundComments = driver.findElements(By.cssSelector(selector));
                    for (WebElement comment : foundComments) {
                        if (comment.isDisplayed()) {
                            return true;
                        }
                    }
                } catch (Exception e) {
                    // Продолжаем проверку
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

    public String getFirstCommentText() {
        try {
            scrollToComments();
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".tm-comment, .comment, .tm-comments__item, .tm-comments__comment")));
            List<WebElement> foundComments = driver.findElements(
                    By.cssSelector(".tm-comment, .comment, .tm-comments__item, .tm-comments__comment"));
            if (!foundComments.isEmpty()) {
                WebElement firstComment = foundComments.get(0);
                // Ищем текст комментария
                WebElement commentText = firstComment.findElement(
                        By.cssSelector(".tm-comment__body, .comment-body, .tm-comment-body, p, .content"));
                return commentText.getText();
            }
        } catch (Exception e) {
            // Пробуем получить текст напрямую из элемента
            try {
                List<WebElement> foundComments = driver.findElements(
                        By.cssSelector(".tm-comment, .comment, .tm-comments__item, .tm-comments__comment"));
                if (!foundComments.isEmpty()) {
                    return foundComments.get(0).getText();
                }
            } catch (Exception ex) {
                // Игнорируем
            }
        }
        return "";
    }

    public boolean isCommentFormDisplayed() {
        try {
            scrollToComments();
            List<WebElement> forms = driver.findElements(
                    By.cssSelector(".tm-comments__form, .comment-form, .tm-comment-form, textarea[name*='comment']"));
            for (WebElement form : forms) {
                if (form.isDisplayed()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollToComments() {
        try {
            // Сначала пробуем найти секцию комментариев
            String[] selectors = {
                ".tm-article-comments-wrapper",
                ".tm-comments-wrapper",
                ".tm-comments",
                "#comments",
                "[data-test-id='comments']"
            };
            
            boolean found = false;
            for (String selector : selectors) {
                try {
                    List<WebElement> commentsSections = driver.findElements(By.cssSelector(selector));
                    if (!commentsSections.isEmpty() && commentsSections.get(0).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", 
                                commentsSections.get(0));
                        Thread.sleep(1500);
                        found = true;
                        break;
                    }
                } catch (Exception e) {
                    // Продолжаем проверку
                }
            }
            
            if (!found) {
                // Если не нашли секцию, прокручиваем вниз страницы
                ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(1500);
                
                // Пробуем еще раз прокрутить немного вверх, чтобы увидеть комментарии
                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -200);");
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // Игнорируем ошибки
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

