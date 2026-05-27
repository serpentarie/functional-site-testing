import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DedicatedServersPage extends BasePage {

    private final String pageHeader = "//h1[contains(text(), 'Выделенные серверы')]";

    private final String dataCenterContainer =
            "//div[contains(@class,'ui-select') and .//div[contains(@class,'ui-label') and contains(normalize-space(.),'Дата-центр')]]";

    private final String dataCenterTrigger =
            dataCenterContainer + "//div[contains(@class,'content') and contains(@class,'cursor-pointer')]";

    private final String dataCenterPopup =
            dataCenterContainer + "//div[@data-selenium='ui-select-options']";

    private final String dataCenterOptionTpl =
            dataCenterPopup
                    + "//div[contains(concat(' ',normalize-space(@class),' '),' option ')]"
                    + "//div[contains(@class,'select-option') and normalize-space(.)='%s']";

    private final String dataCenterSelectedTpl =
            dataCenterContainer
                    + "//div[contains(@class,'input-content')]//div[contains(@class,'select-option') and normalize-space(.)='%s']";

    private final String faqItemByQuestionTpl =
            "//div[contains(@class,'faq-item') and .//div[contains(@class,'question')]//*[contains(normalize-space(.),'%s')]]";

    private final String radioItemByTextTpl =
            "//div[contains(@class,'radio-item')][.//div[normalize-space(.)='%s']]";

    private final String cpuSlider =
            "//input[@data-selenium='page-dedicated-server-servers-ready-filters-cpu-range-from']";
    private final String diskSlider =
            "//input[@data-selenium='page-dedicated-server-servers-ready-filters-disk-range-from']";
    private final String ramSlider =
            "//input[@data-selenium='page-dedicated-server-servers-ready-filters-ram-range-from']";
    private final String priceSlider =
            "//input[@data-selenium='page-dedicated-server-servers-ready-filters-price-range-from']";

    private final String firstServerCard =
            "(//div[contains(@class, 'tw-dedic-servers-item')])[1]";
    private final String firstServerOrderBtn =
            "(//div[contains(@class, 'tw-dedic-servers-item')])[1]//button[contains(@data-selenium, 'btn-order') or contains(@class, 'OrderButton')]";

    private final String durationTabTpl =
            "//div[@data-selenium='page-dedicated-server-servers-ready-tabs-duration_%s']";

    public DedicatedServersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isElementVisible(pageHeader);
    }

    public void selectDataCenter(String cityName) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String selectedCityXpath = String.format(dataCenterSelectedTpl, cityName);
        if (!driver.findElements(By.xpath(selectedCityXpath)).isEmpty()) {
            return;
        }

        WebElement trigger = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(dataCenterTrigger))
        );
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", trigger);

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        for (int i = 0; i < 4; i++) {
            if (!driver.findElements(By.xpath(dataCenterPopup)).isEmpty()) {
                break;
            }
            try {
                trigger.click();
            } catch (Exception e) {
                js.executeScript("arguments[0].click();", trigger);
            }
            try {
                shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dataCenterPopup)));
                break;
            } catch (Exception ignored) {
            }
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dataCenterPopup)));

        String optionXpath = String.format(dataCenterOptionTpl, cityName);
        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(optionXpath))
        );
        try {
            wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", option);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(selectedCityXpath)));
    }

    public void selectCpuIntel() {
        selectRadioOption("Бренд CPU", "Intel");
    }

    public void selectDiskNvme() {
        selectRadioOption("Тип диска", "NVMe");
    }


    private void selectRadioOption(String accordionTitle, String optionText) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String radioXpath = String.format(radioItemByTextTpl, optionText);

        if (driver.findElements(By.xpath(radioXpath)).isEmpty()) {
            String questionXpath = String.format(faqItemByQuestionTpl, accordionTitle)
                    + "//div[contains(@class,'question')]";
            WebElement question = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath(questionXpath))
            );
            js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", question);
            try {
                wait.until(ExpectedConditions.elementToBeClickable(question)).click();
            } catch (Exception e) {
                js.executeScript("arguments[0].click();", question);
            }
        }

        WebElement radio = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(radioXpath))
        );
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", radio);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", radio);
        }

        String activeXpath = radioXpath + "[contains(@class,'active')]";
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(activeXpath)));
    }

    public void setFilters() {
        setRangeSlider(cpuSlider, "8");
        setRangeSlider(diskSlider, "624");
        setRangeSlider(ramSlider, "72");
        setRangeSlider(priceSlider, "33294");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(firstServerCard)));
    }

    public void selectPaymentPeriod(String periodCode) {
        String periodXpath = String.format(durationTabTpl, periodCode);
        click(periodXpath);
    }

    public boolean isTargetServerCorrectlyDisplayed() {
        return isElementVisible(firstServerCard);
    }

    public OrderServerPage clickOrderTargetServer() {
        click(firstServerOrderBtn);
        return new OrderServerPage(driver);
    }
}