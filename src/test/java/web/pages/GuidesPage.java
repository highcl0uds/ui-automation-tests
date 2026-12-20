package web.pages;

import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class GuidesPage extends BasePage {
    private static final By CARDS = By.cssSelector("a[title][href*='blog/']");
    private static final By SORT = By.xpath("//*[normalize-space(text())='Сначала новые']");
    private static final By GUIDE = By.cssSelector("a[href*='blog/prohozhdenie-zadaniya-morok-i-moroka']");

    public GuidesPage(WebDriver driver) {
        super(driver);
    }

    public GuidesPage open() {
        navigate("/blog");
        return waitUntilLoaded();
    }

    public GuidesPage waitUntilLoaded() {
        wait.until(d -> "/blog".equals(path()));
        wait.until(ExpectedConditions.refreshed(d ->
                "Руководства".equalsIgnoreCase(d.findElement(By.tagName("h1")).getText().strip())));
        wait.until(ExpectedConditions.refreshed(d -> !readTitles().isEmpty()));
        return this;
    }

    public String heading() {
        return headingText();
    }

    public GuidePage openMorok() {
        click(GUIDE);
        return new GuidePage(driver);
    }

    public List<String> titles() {
        return wait.until(ExpectedConditions.refreshed(d -> readTitles()));
    }

    private List<String> readTitles() {
        return driver.findElements(CARDS).stream()
                .map(card -> card.getDomAttribute("title"))
                .filter(title -> !title.isBlank()).toList();
    }

    public void oldestFirst() {
        String first = titles().get(0);
        By option = By.xpath("//*[@role='option' and normalize-space(.)='Сначала старые']");
        clickUntilVisible(SORT, option);
        click(option);
        wait.until(ExpectedConditions.urlContains("sort=asc"));
        awaitListChange(first);
    }

    public List<LocalDate> dates() {
        var format = DateTimeFormatter.ofPattern("dd.MM.uuuu");
        return wait.until(ExpectedConditions.refreshed(d -> {
            var cards = d.findElements(CARDS);
            if (cards.size() < 2) return null;
            var texts = cards.stream().map(card -> card.getDomProperty("textContent").strip())
                    .distinct().toList();
            if (texts.size() < 2) return null;
            return texts.stream()
                    .map(text -> LocalDate.parse(text.substring(text.length() - 10), format))
                    .toList();
        }));
    }

    public void openSecondPage() {
        String first = titles().get(0);
        By second = By.xpath("//nav[@aria-label='pagination']//a[normalize-space(.)='2']");
        By active = By.xpath("//nav[@aria-label='pagination']//a[@aria-current='page' and normalize-space(.)='2']");
        clickUntilVisible(second, active);
        awaitListChange(first);
    }

    private void clickUntilVisible(By control, By expected) {
        var response = new WebDriverWait(driver, Duration.ofSeconds(3));
        for (int attempt = 1; attempt <= 3; attempt++) {
            if (ExpectedConditions.visibilityOfElementLocated(expected).apply(driver) != null) return;
            click(control);
            try {
                response.until(ExpectedConditions.visibilityOfElementLocated(expected));
                return;
            } catch (TimeoutException timeout) {
                if (attempt == 3) throw timeout;
            }
        }
    }

    private void awaitListChange(String previous) {
        wait.until(ExpectedConditions.refreshed(d -> {
            var current = readTitles();
            return !current.isEmpty() && !current.get(0).equals(previous);
        }));
    }

    public String currentPage() {
        return visible(By.cssSelector("nav[aria-label='pagination'] a[aria-current='page']")).getText();
    }
}
