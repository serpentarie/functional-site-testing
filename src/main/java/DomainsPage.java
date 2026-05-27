import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DomainsPage extends BasePage {

    private final String pageHeader = "//h1[text()='Регистрация доменов']";

    private final String searchInput = "//input[@data-selenium='page-domains-search-input']";
    private final String checkButton = "//button[@data-selenium='page-domains-search-button']";

    private final String onlyFreeSwitch = "//span[text()='Только свободные']/preceding-sibling::button[@role='switch']";

    private final String filterIcon = "//*[local-name()='svg' and contains(@class, 'filterIcon')]";
    private final String filterHeader = "//h2[text()='Выберите нужные доменные зоны']";

    private final String popularAccordion = "//div[contains(@class, 'cursor-pointer') and contains(., 'Популярные')]";
    private final String comZoneBtn = "//span[text()='.com']";

    private final String lifestyleAccordion = "//div[contains(@class, 'cursor-pointer') and contains(., 'Стиль, образ жизни')]";
    private final String artZoneBtn = "//span[text()='.art']";

    private final String applyFiltersBtn = "//button[contains(text(), 'Применить') or @aria-label='Применить']";

    private final String errorMsg = "//p[contains(@class, 'ErrorMessage') and contains(text(), 'введите корректное доменное имя')]";
    private final String domainBusyStatus = "//span[text()='Домен занят']";
    private final String domainFreeStatus = "//*[contains(text(), 'Домен свободен') or contains(normalize-space(.), 'Домен свободен')]";
    private final String whoisBtn = "//button[@aria-label='Whois']";

    private final String buyButton = "//button[@data-selenium='main-element-pay-button']";
    private final String cartButton = "//button[@data-selenium='page-domains-cart']";
    private final String registrationModalSubmitBtn = "//button[@data-selenium='modal-registration-submit']";

    private final String whoisAdminTpl = "//*[contains(text(), '%s')]";
    private final String domainInCartTpl = "//p[contains(@class, 'truncate') and text()='%s']";
    private final String domainResultTpl = "//*[contains(normalize-space(.), '%s')]";
    private final String specificBuyBtnTpl = "//*[contains(normalize-space(.), '%s')]/ancestor::div[contains(@class, 'container') or contains(@class, 'row') or contains(@class, 'wrap')][1]//button[contains(@data-selenium, 'pay-button') or @data-selenium='page-domains-search-button']";

    public DomainsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isElementVisible(pageHeader);
    }

    public void disableOnlyFreeToggle() {
        WebElement toggle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(onlyFreeSwitch)));
        if ("true".equals(toggle.getAttribute("aria-checked"))) {
            click(onlyFreeSwitch);
        }
    }

    public void searchDomain(String domain) {
        type(searchInput, domain);
        click(checkButton);

        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(domainFreeStatus)),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(domainBusyStatus)),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(errorMsg))
            ));
        } catch (Exception e) {
            System.out.println("Время ожидания результатов поиска истекло.");
        }
    }

    public boolean isErrorMessageDisplayed() {
        return isElementVisible(errorMsg);
    }

    public boolean isDomainBusy() {
        return isElementVisible(domainBusyStatus);
    }

    public boolean isDomainFree() {
        return isElementVisible(domainFreeStatus);
    }

    public void clickWhois() {
        String originalWindow = driver.getWindowHandle();
        click(whoisBtn);

        wait.until(d -> driver.getWindowHandles().size() > 1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public boolean isWhoisAdmin(String expectedAdmin) {
        String adminXpath = String.format(whoisAdminTpl, expectedAdmin);
        return isElementVisible(adminXpath);
    }

    public void openFilters() {
        click(filterIcon);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(filterHeader)));
    }

    public boolean isFilterHeaderDisplayed() {
        return isElementVisible(filterHeader);
    }

    public void expandPopularZonesAndSelectCom() {
        if (driver.findElements(By.xpath(comZoneBtn)).isEmpty() || !driver.findElement(By.xpath(comZoneBtn)).isDisplayed()) {
            click(popularAccordion);
        }
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(comZoneBtn)));
        click(comZoneBtn);
    }

    public void expandLifestyleZonesAndSelectArt() {
        if (driver.findElements(By.xpath(artZoneBtn)).isEmpty() || !driver.findElement(By.xpath(artZoneBtn)).isDisplayed()) {
            WebElement accordionHeader = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(lifestyleAccordion)));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", accordionHeader);

            wait.until(ExpectedConditions.elementToBeClickable(accordionHeader));
            try {
                accordionHeader.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", accordionHeader);
            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(artZoneBtn)));
        click(artZoneBtn);
    }

    public void applyFilters() {
        click(applyFiltersBtn);
    }

    public boolean isDomainResultDisplayed(String domainName) {
        String domainResultXpath = String.format(domainResultTpl, domainName);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(domainResultXpath)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void addSpecificDomainToCart(String domainName) {
        String specificBuyBtnXpath = String.format(specificBuyBtnTpl, domainName);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(specificBuyBtnXpath)));
        click(specificBuyBtnXpath);
    }

    public void openCart() {
        click(cartButton);
    }

    public void addToCartAndGo() {
        click(buyButton);
        openCart();
    }

    public boolean isDomainInCart(String domainName) {
        String domainInCartXpath = String.format(domainInCartTpl, domainName);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(domainInCartXpath)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAuthRequired() {
        return isElementVisible(registrationModalSubmitBtn);
    }
}