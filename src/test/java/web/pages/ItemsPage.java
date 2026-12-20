package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ItemsPage extends BasePage {
    private static final By ARTEFACTS = By.cssSelector("a[href$='/items/artefacts']");

    public ItemsPage(WebDriver driver) {
        super(driver);
    }

    public ItemsPage open() {
        navigate("/items");
        return waitUntilLoaded();
    }

    public ItemsPage waitUntilLoaded() {
        visible(ARTEFACTS);
        return this;
    }

    public String heading() {
        return headingText();
    }

    public ArtefactsPage openArtefacts() {
        click(ARTEFACTS);
        return new ArtefactsPage(driver).waitUntilLoaded();
    }
}
