package mobile.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ArticlePage extends BaseMobilePage {
    private static final By ARTICLE = By.xpath("//android.webkit.WebView[normalize-space(@text) != '']");
    private static final By DESCRIPTION = By.xpath("//*[@resource-id='pcs-edit-section-title-description']");
    private static final By HISTORY = By.xpath(
            "//*[@resource-id='org.wikipedia:id/page_toc_item_text' and @text='History']");
    private static final By HISTORY_HEADING = By.xpath("//*[@resource-id='History' and @text='History']");

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        visible(DESCRIPTION);
        return visible(ARTICLE).getText();
    }

    public String description() {
        return visible(DESCRIPTION).getText();
    }

    public String openHistory() {
        visible(ARTICLE);
        tap(id("page_contents"));
        tap(HISTORY);
        return visible(HISTORY_HEADING).getText();
    }
}
