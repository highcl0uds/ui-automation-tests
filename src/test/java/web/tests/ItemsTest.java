package web.tests;

import java.util.Locale;
import org.testng.annotations.Test;
import org.testng.Assert;
import web.pages.ArtefactsPage;
import web.pages.HomePage;
import web.pages.ItemPage;
import web.pages.ItemsPage;

public class ItemsTest extends BaseTest {
    @Test(groups = "web", description = "WEB-01. Переход с главной страницы в каталог предметов")
    public void opensItemsCatalogFromHome() {
        HomePage home = new HomePage(driver);
        home.open();

        ItemsPage items = home.openItems();

        Assert.assertEquals(items.heading(), "СПИСОК ПРЕДМЕТОВ");
        Assert.assertEquals(items.path(), "/items");
    }

    @Test(groups = "web", description = "WEB-02. Открытие категории артефактов из каталога")
    public void opensArtefactsCategory() {
        ItemsPage items = new ItemsPage(driver).open();
        ArtefactsPage category = items.openArtefacts();

        Assert.assertEquals(category.path(), "/items/artefacts");
        Assert.assertFalse(category.visibleCards().isEmpty(), "Категория пуста");
    }

    @Test(groups = "web", description = "WEB-03. Открытие карточки Морозец")
    public void opensFrostDetails() {
        ArtefactsPage category = new ArtefactsPage(driver).open();
        ItemPage item = category.openFrost();

        Assert.assertEquals(item.heading().toLowerCase(Locale.ROOT), "морозец");
        Assert.assertEquals(item.path(), "/items/artefacts/ljn2");
    }

    @Test(groups = "web", description = "WEB-04. Фильтрация артефактов по термическому классу")
    public void filtersThermalArtefacts() {
        ArtefactsPage category = new ArtefactsPage(driver).open();
        Assert.assertTrue(category.visibleCards().stream().anyMatch(card ->
                card.toLowerCase(Locale.ROOT).contains("трансформатор")), "Нет контрольной карточки");

        category.selectThermalClass();

        var cards = category.visibleCards();
        Assert.assertTrue(cards.stream().anyMatch(card ->
                card.toLowerCase(Locale.ROOT).contains("морозец")), "Морозец исчез после фильтрации");
        for (String card : cards) {
            Assert.assertTrue(card.toLowerCase(Locale.ROOT).contains("термические"),
                    "Неверный класс у карточки " + card);
        }
    }
}
