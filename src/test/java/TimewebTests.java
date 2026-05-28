import org.testng.Assert;
import org.testng.annotations.Test;

public class TimewebTests extends BaseTest {

    @Test
    public void testTakenDomainShowsWhois() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DomainsPage domainsPage = mainPage.goToDomains();

        Assert.assertTrue(domainsPage.isPageLoaded(), "Страница доменов не загрузилась");

        domainsPage.disableOnlyFreeToggle();
        domainsPage.searchDomain("itmo.ru");

        Assert.assertTrue(domainsPage.isDomainBusy(), "Статус 'Домен занят' не появился");
        domainsPage.clickWhois();

        Assert.assertTrue(domainsPage.isWhoisAdmin("ITMO University"), "Администратор домена не совпадает с ожидаемым");
    }

    @Test
    public void testDomainZonesFilter() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DomainsPage domainsPage = mainPage.goToDomains();

        Assert.assertTrue(domainsPage.isPageLoaded(), "Страница доменов не загрузилась");
        domainsPage.openFilters();
        Assert.assertTrue(domainsPage.isFilterHeaderDisplayed(), "Заголовок 'Выберите нужные доменные зоны' не найден");

        domainsPage.expandPopularZonesAndSelectCom();
        domainsPage.expandLifestyleZonesAndSelectArt();
        domainsPage.applyFilters();

        domainsPage.searchDomain("niceartnice");

        Assert.assertTrue(domainsPage.isDomainResultDisplayed("niceartnice.com"), "Домен niceartnice.com не найден в выдаче");
        Assert.assertTrue(domainsPage.isDomainResultDisplayed("niceartnice.art"), "Домен niceartnice.art не найден в выдаче");

        domainsPage.addSpecificDomainToCart("niceartnice.com");
        domainsPage.addSpecificDomainToCart("niceartnice.art");

        domainsPage.openCart();
        Assert.assertTrue(domainsPage.isDomainInCart("niceartnice.com"), "niceartnice.com не добавлен в корзину");
        Assert.assertTrue(domainsPage.isDomainInCart("niceartnice.art"), "niceartnice.art не добавлен в корзину");
    }

    @Test
    public void testInvalidDomainError() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DomainsPage domainsPage = mainPage.goToDomains();

        Assert.assertTrue(domainsPage.isPageLoaded(), "Страница доменов не загрузилась");
        domainsPage.searchDomain("n");

        Assert.assertTrue(domainsPage.isErrorMessageDisplayed(), "Ошибка валидации домена не отобразилась");
    }

    @Test
    public void testAvailableDomainPurchaseFlow() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DomainsPage domainsPage = mainPage.goToDomains();

        Assert.assertTrue(domainsPage.isPageLoaded(), "Страница доменов не загрузилась");

        String uniqueDomain = "nonoobo" + System.currentTimeMillis() + ".ru";
        domainsPage.searchDomain(uniqueDomain);

        Assert.assertTrue(domainsPage.isDomainFree(), "Статус 'Домен свободен' не появился");

        domainsPage.addToCartAndGo();

        Assert.assertTrue(domainsPage.isDomainInCart(uniqueDomain), "Домен не найден в корзине");
        Assert.assertTrue(domainsPage.isAuthRequired(), "Страница регистрации не открылась");
    }

    @Test
    public void testDedicatedServerRentFlowFull() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DedicatedServersPage serversPage = mainPage.goToDedicatedServers();

        Assert.assertTrue(serversPage.isPageLoaded(), "Страница выделенных серверов не загрузилась");

        serversPage.selectDataCenter("Москва");
        serversPage.selectCpuBrand("Intel");
        serversPage.selectDiskType("NVMe");
        serversPage.setFilters();
        serversPage.selectPaymentPeriod("3month");

        Assert.assertTrue(serversPage.isTargetServerCorrectlyDisplayed(), "После фильтрации не найдено ни одного сервера");

        OrderServerPage orderPage = serversPage.clickOrderTargetServer();
        Assert.assertTrue(orderPage.isPageLoaded(), "Страница заказа не открылась");

        orderPage.selectOS("Debian 11");
        orderPage.selectSoftware("ISPmanager 6 Lite");

        Assert.assertTrue(orderPage.isTotalPriceCorrect(), "Итоговая цена не отображается");
        orderPage.clickFinalOrder();
        Assert.assertTrue(orderPage.isRegistrationModalDisplayed(), "Модальное окно 'Регистрация' не появилось");
    }

    @Test
    public void testDedicatedServerRentOnlyLocation() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DedicatedServersPage serversPage = mainPage.goToDedicatedServers();

        Assert.assertTrue(serversPage.isPageLoaded(), "Страница выделенных серверов не загрузилась");
        serversPage.selectDataCenter("Москва");
        Assert.assertTrue(serversPage.isTargetServerCorrectlyDisplayed(), "Серверы не отображаются");

        OrderServerPage orderPage = serversPage.clickOrderTargetServer();
        Assert.assertTrue(orderPage.isPageLoaded(), "Страница заказа не открылась");
    }

    @Test
    public void testDedicatedServerRentOnlyPaymentPeriod() {
        MainPage mainPage = new MainPage(getDriver()).open();
        DedicatedServersPage serversPage = mainPage.goToDedicatedServers();

        Assert.assertTrue(serversPage.isPageLoaded(), "Страница выделенных серверов не загрузилась");
        serversPage.selectPaymentPeriod("3month");
        Assert.assertTrue(serversPage.isTargetServerCorrectlyDisplayed(), "Серверы не отображаются");

        OrderServerPage orderPage = serversPage.clickOrderTargetServer();
        Assert.assertTrue(orderPage.isPageLoaded(), "Страница заказа не открылась");
    }
}