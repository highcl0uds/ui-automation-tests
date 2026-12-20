package mobile.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BaseMobilePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BaseMobilePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    protected static By id(String name) {
        return By.id("org.wikipedia:id/" + name);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(locator)));
    }

    protected void waitForEither(By first, By second) {
        wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(first),
                ExpectedConditions.visibilityOfElementLocated(second)));
    }

    protected void tap(By locator) {
        ExpectedCondition<WebElement> clickable = ExpectedConditions.elementToBeClickable(locator);
        wait.until(ExpectedConditions.refreshed(browser -> {
            WebElement element = clickable.apply(browser);
            if (element == null) return false;
            element.click();
            return true;
        }));
    }
}
