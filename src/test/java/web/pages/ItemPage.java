package web.pages;

import org.openqa.selenium.WebDriver;

public class ItemPage extends BasePage {
    public ItemPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return headingText();
    }
}
