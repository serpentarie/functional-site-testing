import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage extends BasePage {

    private final String domainsMenuBtn = "//a[@data-analytics='menu-btn-Tlds']";
    private final String dedicatedServersMenuBtn = "//a[@data-analytics='menu-btn-dedicated-server']";
    private final String cookieAcceptBtn = "//button[contains(., 'Согласен')]";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage open() {
        driver.get("https://timeweb.com/ru/");
        closeCookiesIfPresent();
        return this;
    }

    private void closeCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement btn = shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath(cookieAcceptBtn)));
            btn.click();
        } catch (Exception ignored) {
        }
    }

    public DomainsPage goToDomains() {
        click(domainsMenuBtn);
        return new DomainsPage(driver);
    }

    public DedicatedServersPage goToDedicatedServers() {
        click(dedicatedServersMenuBtn);
        return new DedicatedServersPage(driver);
    }
}