package web.pages;

import java.util.List;
import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ArtefactsPage extends BasePage {
    private static final By CARDS = By.cssSelector("a[href*='artefacts/']");
    private static final By FROST = By.xpath("//a[contains(@href,'artefacts/') and "
            + "(contains(.,'Морозец') or contains(.,'МОРОЗЕЦ') or .//img[@alt='Морозец'])]");
    private static final By FILTER = By.xpath(
            "//h3[contains(.,'Фильтр по классу')]/following::*[normalize-space(.)='Все'][1]");
    private static final By THERMAL = By.xpath(
            "//*[normalize-space(.)='Термические' and not(ancestor-or-self::a) and not(*)]");

    public ArtefactsPage(WebDriver driver) {
        super(driver);
    }

    public ArtefactsPage open() {
        navigate("/items/artefacts");
        return waitUntilLoaded();
    }

    public ArtefactsPage waitUntilLoaded() {
        visibleCards();
        return this;
    }

    public ItemPage openFrost() {
        click(FROST);
        return new ItemPage(driver);
    }

    private List<String> readCards() {
        return driver.findElements(CARDS).stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .toList();
    }

    public List<String> visibleCards() {
        return wait.until(ExpectedConditions.refreshed(browser -> {
            var cards = readCards();
            return cards.isEmpty() ? null : cards;
        }));
    }

    public void selectThermalClass() {
        click(FILTER);
        click(THERMAL);
        wait.until(ExpectedConditions.refreshed(browser -> {
            var cards = readCards();
            return !cards.isEmpty() && cards.stream().allMatch(text ->
                    text.toLowerCase(Locale.ROOT).contains("термические"));
        }));
    }
}
