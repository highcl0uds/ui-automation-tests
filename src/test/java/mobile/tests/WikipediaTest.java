package mobile.tests;

import mobile.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaTest extends BaseMobileTest {
    private static final String QUERY = "Hydrogen";
    private static final String DESCRIPTION = "Chemical element with atomic number 1 (H)";

    private SearchPage searchHydrogen() {
        var search = new SearchPage(driver).open();
        search.search(QUERY);
        return search;
    }

    @Test(groups = "mobile", description = "MOB-01. Открытие поиска")
    public void opensSearch() {
        Assert.assertTrue(new SearchPage(driver).open().ready());
    }

    @Test(groups = "mobile", description = "MOB-02. В выдаче есть статья о водороде")
    public void findsHydrogen() {
        Assert.assertEquals(searchHydrogen().resultTitle(QUERY), QUERY);
    }

    @Test(groups = "mobile", description = "MOB-03. Заголовок и атомный номер водорода")
    public void opensHydrogen() {
        var article = searchHydrogen().openArticle(QUERY);
        Assert.assertEquals(article.title(), QUERY);
        Assert.assertEquals(article.description(), DESCRIPTION);
    }

    @Test(groups = "mobile", description = "MOB-04. Очистка запроса и возврат к истории поиска")
    public void clearsSearch() {
        var search = searchHydrogen();
        search.clearQuery(DESCRIPTION);
        String text = search.fieldText();
        Assert.assertTrue(text.isBlank() || text.equals("Search Wikipedia"), text);
    }

    @Test(groups = "mobile", description = "MOB-05. Переход к разделу History через содержание")
    public void opensHistorySection() {
        var article = searchHydrogen().openArticle(QUERY);
        Assert.assertEquals(article.openHistory(), "History");
    }
}
