package web.tests;

import java.util.Locale;
import org.testng.annotations.Test;
import org.testng.Assert;
import web.pages.GuidePage;
import web.pages.GuidesPage;
import web.pages.HomePage;

public class GuidesTest extends BaseTest {
    @Test(groups = "web", description = "WEB-05. Переход в руководства с главной страницы")
    public void opensGuidesFromHome() {
        HomePage home = new HomePage(driver);
        home.open();
        GuidesPage guides = home.openGuides();
        Assert.assertEquals(guides.path(), "/blog");
        Assert.assertEquals(guides.heading().toLowerCase(Locale.ROOT), "руководства");
    }

    @Test(groups = "web", description = "WEB-06. Открытие статьи Морок и морока")
    public void opensGuide() {
        GuidePage guide = new GuidesPage(driver).open().openMorok();
        Assert.assertEquals(guide.heading().toLowerCase(Locale.ROOT), "«морок и морока»");
        Assert.assertEquals(guide.path(), "/blog/prohozhdenie-zadaniya-morok-i-moroka");
    }

    @Test(groups = "web", description = "WEB-07. Сначала старые руководства")
    public void sortsOldestFirst() {
        GuidesPage guides = new GuidesPage(driver).open();
        guides.oldestFirst();
        var dates = guides.dates();
        Assert.assertEquals(dates, dates.stream().sorted().toList(), "Порядок дат публикации");
    }

    @Test(groups = "web", description = "WEB-08. Переход на вторую страницу руководств")
    public void opensSecondPage() {
        GuidesPage guides = new GuidesPage(driver).open();
        var firstPage = guides.titles();
        guides.openSecondPage();
        Assert.assertEquals(guides.currentPage(), "2");
        Assert.assertTrue(java.util.Collections.disjoint(firstPage, guides.titles()),
                "На второй странице повторяются статьи с первой");
    }
}
