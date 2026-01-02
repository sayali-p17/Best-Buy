
package com.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); 							// Initialize @FindBy (Page Object)
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(90)); 		// Shared explicit wait
    }

    // Navigate to a Best Buy URL
    public void getURL(String url) {
        driver.get(url);
    }

    // Wait until element is clickable; ignores common transient DOM issues
    public void waitUntilElementToBeClickable(WebElement element) {
        wait.ignoring(StaleElementReferenceException.class)
            .ignoring(NoSuchElementException.class)
            .until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(element)
            ));
    }

    // Wait until element is visible; refreshed to handle re-renders
    public void waitUntilVisibilityOfElement(WebElement element) {
        wait.ignoring(StaleElementReferenceException.class)
            .ignoring(NoSuchElementException.class)
            .until(ExpectedConditions.refreshed(
                ExpectedConditions.visibilityOf(element)
            ));
    }

    // Wait until the browser reports the document is fully loaded
    public void waitUntilDocumentReady() {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(webDriver ->
            ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete")
        );
    }

    // Scroll down to nudge content into view
    public void jsExecute() {
        JavascriptExecutor javaexe = (JavascriptExecutor) driver;
        javaexe.executeScript("window.scrollBy(0,300)");
    }

    // Scroll using Actions to a relative offset
    public void scrollByActions(int x, int y) {
        new Actions(driver)
            .scrollByAmount(x, y)
            .perform();
    }

    // Press Enter via Robot
    public void enterKey() {
        try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } 
        catch (AWTException e) {
            throw new RuntimeException("Failed to press Enter using Robot", e);
        }
    }
}
