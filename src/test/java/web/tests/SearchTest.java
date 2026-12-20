package web.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import web.pages.HeaderSearch;
import web.pages.HomePage;
import web.pages.ItemPage;

public class SearchTest extends BaseTest {
    @Test(groups = "web", description = "WEB-09. Поиск артефакта Призма через лупу в шапке сайта")
    public void findsPrismFromHeader() {
        String prismPath = "/items/artefacts/y5w3";
        HomePage home = new HomePage(driver);
        home.open();
        HeaderSearch search = home.openSearch();
        search.search("призма");
        Assert.assertEquals(search.resultText(prismPath), "Призма Артефакты");

        ItemPage item = search.openItem(prismPath);
        Assert.assertEquals(item.heading(), "Призма");
        Assert.assertEquals(item.path(), prismPath);
    }
}
