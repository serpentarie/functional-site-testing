import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private final String domainsMenuBtn = "//a[@data-selenium='header-menu-btn-Tlds']";
    private final String dedicatedServersMenuBtn = "//a[.//div[contains(text(), 'Выделенные серверы')]]";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage open() {
        driver.get("https://timeweb.com/ru/");
        return this;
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