import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DedicatedServersPage extends BasePage {

    private final String pageHeader = "//h1[contains(text(), 'Выделенные серверы')]";
    private final String dataCenterContainer = "//div[contains(@class,'ui-select') and .//div[contains(@class,'ui-label') and contains(normalize-space(.),'Дата-центр')]]";
    private final String dataCenterTrigger = dataCenterContainer + "//div[contains(@class,'content') and contains(@class,'cursor-pointer')]";
    private final String dataCenterPopup = dataCenterContainer + "//div[@data-selenium='ui-select-options']";
    private final String dataCenterOptionTpl = dataCenterPopup + "//div[contains(concat(' ',normalize-space(@class),' '),' option ')]//div[contains(@class,'select-option') and normalize-space(.)='%s']";
    private final String dataCenterSelectedTpl = dataCenterContainer + "//div[contains(@class,'input-content')]//div[contains(@class,'select-option') and normalize-space(.)='%s']";
    private final String faqItemByQuestionTpl = "//div[contains(@class,'faq-item') and .//div[contains(@class,'question')]//*[contains(normalize-space(.),'%s')]]";
    private final String radioItemByTextTpl = "//div[contains(@class,'radio-item')][.//div[normalize-space(.)='%s']]";

    private final String cpuSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-cpu-range-from']";
    private final String diskSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-disk-range-from']";
    private final String ramSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-ram-range-from']";
    private final String priceSlider = "//input[@data-selenium='page-dedicated-server-servers-ready-filters-price-range-from']";

    private final String firstServerCard = "(//div[contains(@class, 'tw-dedic-servers-item')])[1]";
    private final String firstServerOrderBtn = "(//div[contains(@class, 'tw-dedic-servers-item')])[1]//button[contains(@data-selenium, 'btn-order') or contains(@class, 'OrderButton')]";
    private final String durationTabTpl = "//div[@data-selenium='page-dedicated-server-servers-ready-tabs-duration_%s']";
    private final String faqQuestion = "//div[contains(@class,'question')]";
    private final String radioActive = "[contains(@class,'active')]";

    private static final String CPU_VALUE = "8";
    private static final String DISK_VALUE = "624";
    private static final String RAM_VALUE = "72";
    private static final String PRICE_VALUE = "33294";

    public DedicatedServersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstServerCard)));
        return isElementVisible(pageHeader);
    }

    private void waitForUpdate(Runnable action) {
        WebElement oldCard = null;
        try { oldCard = driver.findElement(By.xpath(firstServerCard)); } catch (Exception ignored) {}

        action.run();

        if (oldCard != null) {
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
                shortWait.until(ExpectedConditions.stalenessOf(oldCard));
            } catch (Exception ignored) {}
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstServerCard)));
    }

    public void selectDataCenter(String cityName) {
        String selectedXpath = String.format(dataCenterSelectedTpl, cityName);
        if (isElementVisible(selectedXpath)) return;

        withCardRefresh(() -> {
            clickAndWaitForPopup(dataCenterTrigger, dataCenterPopup);
            click(String.format(dataCenterOptionTpl, cityName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(selectedXpath)));
        });
    }

    public void selectCpuBrand(String brand) {
        waitForUpdate(() -> selectRadioOption("Бренд CPU", brand));
    }

    public void selectDiskType(String type) {
        waitForUpdate(() -> selectRadioOption("Тип диска", type));
    }

    private void selectRadioOption(String accordionTitle, String optionText) {
        String radioXpath    = String.format(radioItemByTextTpl, optionText);
        String questionXpath = String.format(faqItemByQuestionTpl, accordionTitle) + faqQuestion;

        if (!isElementVisible(radioXpath)) {
            click(questionXpath);
        }

        click(radioXpath);
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath(radioXpath + radioActive)));
    }

    private void withCardRefresh(Runnable action) {
        WebElement old = null;
        try { old = driver.findElement(By.xpath(firstServerCard)); } catch (Exception ignored) {}
        action.run();
        WebElement captured = old;
        if (captured != null) {
            try { new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.stalenessOf(captured)); }
            catch (Exception ignored) {}
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstServerCard)));
    }


    public void setFilters() {
        setRangeSlider(cpuSlider, CPU_VALUE);
        setRangeSlider(diskSlider, DISK_VALUE);
        setRangeSlider(ramSlider, RAM_VALUE);
        setRangeSlider(priceSlider, PRICE_VALUE);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstServerCard)));
    }

    public void selectPaymentPeriod(String periodCode) {
        waitForUpdate(() -> {
            String periodXpath = String.format(durationTabTpl, periodCode);
            click(periodXpath);
        });
    }

    public boolean isTargetServerCorrectlyDisplayed() {
        return isElementVisible(firstServerCard);
    }

    public OrderServerPage clickOrderTargetServer() {
        WebElement orderBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(firstServerOrderBtn)));
        safeClick(orderBtn);
        return new OrderServerPage(driver);
    }
}