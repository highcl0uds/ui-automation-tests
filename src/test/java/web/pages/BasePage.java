package web.pages;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    private static final URI BASE_URL = URI.create(System.getProperty("baseUrl", "https://stalzone.wiki"));
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public String path() {
        return URI.create(driver.getCurrentUrl()).getPath().replaceFirst("/$", "");
    }

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected void navigate(String path) {
        driver.get(BASE_URL.resolve(path).toString());
    }

    protected String headingText() {
        return wait.until(ExpectedConditions.refreshed(browser -> {
            String title = browser.findElement(By.tagName("h1")).getText().strip();
            return title.isEmpty() ? null : title;
        }));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        var clickable = ExpectedConditions.elementToBeClickable(locator);
        wait.until(ExpectedConditions.refreshed(browser -> {
            WebElement element = clickable.apply(browser);
            if (element == null) {
                return false;
            }
            element.click();
            return true;
        }));
    }
}
