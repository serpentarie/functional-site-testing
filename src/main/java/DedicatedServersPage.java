import org.openqa.selenium.WebDriver;

public class DedicatedServersPage extends BasePage {

    private final String pageHeader = "//h1[contains(text(), 'Выделенные серверы')]";
    private final String moscowTab = "//div[contains(text(), 'Москва')]";

    private final String cpuSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-cpu-range-from']";
    private final String diskSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-disk-range-from']";
    private final String ramSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-ram-range-from']";
    private final String priceSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-price-range-from']";

    private final String intelRadioBtn = "//*[contains(text(), 'Intel')]";
    private final String nvmeRadioBtn = "//*[contains(text(), 'NVMe')]";

    private final String threeMonthsTab = "//div[@data-selenium='page-dedicated-server-servers-ready-tabs-duration_3month']";

    private final String firstServerCard = "(//div[contains(@class, 'tw-dedic-servers-item')])[1]";
    private final String firstServerOrderBtn = "(//div[contains(@class, 'tw-dedic-servers-item')])[1]//button[contains(@data-selenium, 'btn-order')]";

    public DedicatedServersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isElementVisible(pageHeader);
    }

    public void selectMoscowDataCenter() {
        try { click(moscowTab); } catch (Exception e) { }
    }

    // Методы для Intel и NVMe
    public void selectIntel() {
        click(intelRadioBtn);
    }

    public void selectNVMe() {
        click(nvmeRadioBtn);
    }

    // Метод для ползунков
    public void setFilters() {
        setRangeSlider(cpuSlider, "8");
        setRangeSlider(diskSlider, "624");
        setRangeSlider(ramSlider, "72");
        setRangeSlider(priceSlider, "33294");
    }

    public void selectThreeMonthsPeriod() {
        click(threeMonthsTab);
    }

    public boolean isTargetServerCorrectlyDisplayed() {
        return isElementVisible(firstServerCard);
    }

    public OrderServerPage clickOrderTargetServer() {
        click(firstServerOrderBtn);
        return new OrderServerPage(driver);
    }
}