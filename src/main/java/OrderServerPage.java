import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderServerPage extends BasePage {

    private final String pageHeader = "//h1[contains(text(), 'Заказать сервер')]";
    private final String radioItemByLabelTpl = "//div[contains(@class,'radio-item')][.//div[contains(@class,'label')]//div[normalize-space(.)='%s']]";
    private final String finalOrderBtn = "//button[contains(@class,'orBtn')][.//span[contains(normalize-space(.),'Заказать')]]";
    private final String totalPriceText = "//button[contains(@class,'orBtn')]//span[contains(normalize-space(.),'Заказать') and (contains(.,'руб') or contains(.,'₽'))]";
    private final String registrationModalTitle = "//div[contains(@class,'title') and normalize-space(.)='Регистрация']";
    private final String submitRegistrationBtn = "//button[@data-selenium='modal-registration-submit']";

    public OrderServerPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(pageHeader)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void selectOS(String osName) {
        selectRadioByLabel(osName);
    }

    public void selectSoftware(String softwareName) {
        selectRadioByLabel(softwareName);
    }

    private void selectRadioByLabel(String labelText) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String xpath = String.format(radioItemByLabelTpl, labelText);

        WebElement radio = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", radio);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(radio)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", radio);
        }
    }

    public boolean isTotalPriceCorrect() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(totalPriceText)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickFinalOrder() {
        click(finalOrderBtn);
    }

    public boolean isRegistrationModalDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(registrationModalTitle)));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(submitRegistrationBtn)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}