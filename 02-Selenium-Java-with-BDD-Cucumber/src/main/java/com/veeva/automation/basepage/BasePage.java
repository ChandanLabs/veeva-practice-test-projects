package com.veeva.automation.basepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement waitForTheVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void sendText(By locator, String mess) {
        WebElement element = waitForTheVisibility(locator);
        element.clear();
        element.sendKeys(mess);
    }

    public void getText(By locator, String mess) {
        WebElement element = waitForTheVisibility(locator);
        element.getText();
    }

    public void click(By locator) {
        WebElement element = waitForTheVisibility(locator);
        element.click();
    }

    public void scrollToView(By locator) {
        WebElement element = waitForTheVisibility(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public boolean checkIn(By locator) {
        WebElement element = waitForTheVisibility(locator);
        if (element.isEnabled()) {
            element.click();
            return true;
        }
        return false;
    }
}
