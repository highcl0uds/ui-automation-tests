package mobile.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Quotes;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage extends BaseMobilePage {
    private static final By NAV = id("main_nav_bar");
    private static final By TAB = By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']//*[@text='Search']");
    private static final By CARD = id("search_card");
    private static final By FIELD = id("search_src_text");
    private static final By ARTICLE = id("page_fragment");
    private static final By CLEAR = id("search_close_btn");
    private static final By RECENT = id("list_title");
    private static final By WIDGET_CLOSE = By.xpath(
            "//*[@resource-id='org.wikipedia:id/design_bottom_sheet']//*[@content-desc='Close']");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public SearchPage open() {
        waitForEither(NAV, ARTICLE);
        if (driver.findElements(NAV).isEmpty()) {
            driver.navigate().back();
        }
        tap(TAB);
        waitForEither(CARD, WIDGET_CLOSE);
        if (!driver.findElements(WIDGET_CLOSE).isEmpty()) {
            tap(WIDGET_CLOSE);
        }
        tap(CARD);
        return this;
    }

    public boolean ready() {
        return visible(FIELD).isEnabled();
    }

    public void search(String query) {
        visible(FIELD).sendKeys(query);
    }

    private By resultText(String text) {
        return By.xpath("//*[@resource-id='org.wikipedia:id/fragment_search_results']"
                + "//*[@text=" + Quotes.escape(text) + "]");
    }

    public String resultTitle(String title) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(RECENT));
        return visible(resultText(title)).getText();
    }

    public ArticlePage openArticle(String title) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(RECENT));
        tap(resultText(title));
        return new ArticlePage(driver);
    }

    public void clearQuery(String resultDescription) {
        By description = resultText(resultDescription);
        visible(description);
        tap(CLEAR);
        visible(RECENT);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(description));
    }

    public String fieldText() {
        return visible(FIELD).getText();
    }
}
