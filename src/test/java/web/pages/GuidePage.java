package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;

public class GuidePage extends BasePage {
    public GuidePage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        wait.until(ExpectedConditions.urlContains("/blog/"));
        return wait.until(ExpectedConditions.refreshed(d -> {
            String title = d.findElement(By.tagName("h1")).getText().strip();
            return title.isEmpty() || title.equalsIgnoreCase("Руководства") ? null : title;
        }));
    }
}
