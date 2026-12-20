package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final By ITEMS_LINK = By.linkText("Предметы");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        navigate("/");
    }

    public GuidesPage openGuides() {
        By guides = By.cssSelector("header a[href$='/blog']");
        By community = By.xpath("//header//*[normalize-space(text())='Сообщество']");
        wait.until(ExpectedConditions.refreshed(browser -> {
            for (var link : browser.findElements(guides)) {
                if (link.isDisplayed() && link.isEnabled()) {
                    link.click();
                    return true;
                }
            }
            var menu = browser.findElement(community);
            new Actions(browser).moveToElement(menu).perform();
            if (browser.findElements(guides).stream().noneMatch(e -> e.isDisplayed())) {
                menu.click();
            }
            return false;
        }));
        return new GuidesPage(driver).waitUntilLoaded();
    }

    public ItemsPage openItems() {
        click(ITEMS_LINK);
        return new ItemsPage(driver).waitUntilLoaded();
    }

    public HeaderSearch openSearch() {
        HeaderSearch search = new HeaderSearch(driver);
        search.open();
        return search;
    }
}
