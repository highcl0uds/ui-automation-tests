package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HeaderSearch extends BasePage {
    private static final By BUTTON = By.xpath(
            "//header//button[.//*[local-name()='use' and @*[local-name()='href' and contains(.,'#search')]]]");
    private static final By INPUT = By.cssSelector("input[data-slot='input']");


    public HeaderSearch(WebDriver driver) {
        super(driver);
    }

    void open() {
        wait.until(ExpectedConditions.refreshed(d -> {
            if (d.findElements(INPUT).stream().anyMatch(WebElement::isDisplayed)) return true;
            for (WebElement button : d.findElements(BUTTON)) {
                if (button.isDisplayed() && button.isEnabled()) {
                    button.click();
                    break;
                }
            }
            return false;
        }));
    }

    public void search(String query) {
        WebElement input = visible(INPUT);
        input.clear();
        input.sendKeys(query);
    }

    private By itemLink(String path) {
        return By.cssSelector("a[href='" + path + "']");
    }

    public String resultText(String path) {
        return wait.until(ExpectedConditions.refreshed(d -> {
            String text = d.findElement(itemLink(path)).getText().strip().replaceAll("\\s+", " ");
            return text.isEmpty() ? null : text;
        }));
    }

    public ItemPage openItem(String expectedPath) {
        click(itemLink(expectedPath));
        wait.until(d -> expectedPath.equals(path()));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(INPUT));
        return new ItemPage(driver);
    }
}
