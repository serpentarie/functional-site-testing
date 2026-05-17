import org.openqa.selenium.WebDriver;

public class OrderServerPage extends BasePage {

    private final String pageHeader = "//h1[contains(text(), 'Заказать сервер')]";

    private final String debianOS = "//div[text()='Debian 11']/ancestor::div[contains(@class, 'radio-item')]";
    private final String ispManagerPanel = "//div[text()='ISPmanager 6 Lite']/ancestor::div[contains(@class, 'radio-item')]";
    private final String fastNetwork = "//div[text()='2.5 Гбит/c']/ancestor::div[contains(@class, 'radio-item')]";

    private final String finalOrderBtn = "//button[contains(@class, 'orBtn') and contains(span, 'Заказать')]";

    private final String registrationModalTitle = "//div[contains(@class, 'title') and text()='Регистрация']";
    private final String submitRegistrationBtn = "//button[@data-selenium='modal-registration-submit']";

    public OrderServerPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return isElementVisible(pageHeader);
    }

    public void selectDebian() {
        click(debianOS);
    }

    public void selectISPManager() {
        click(ispManagerPanel);
    }

    public void selectFastNetwork() {
        click(fastNetwork);
    }

    private final String totalPriceText = "//div[contains(@class, 'or__line-desc') and contains(text(), '₽')]";

    public boolean isTotalPriceCorrect() {
        return isElementVisible(totalPriceText);
    }

    public void clickFinalOrder() {
        click(finalOrderBtn);
    }

    public boolean isRegistrationModalDisplayed() {
        return isElementVisible(registrationModalTitle) && isElementVisible(submitRegistrationBtn);
    }
}