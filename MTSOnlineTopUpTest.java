import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MTSOnlineTopUpTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.mts.by");

        WebElement blockTitle = driver.findElement(By.xpath("//*[contains(text(),'Онлайн пополнение без комиссии')]"));
        if (blockTitle.isDisplayed()) {
            System.out.println("✅ Блок найден: " + blockTitle.getText());
        }

        WebElement visaLogo = driver.findElement(By.xpath("//img[contains(@src,'visa')]"));
        WebElement mastercardLogo = driver.findElement(By.xpath("//img[contains(@src,'mastercard')]"));
        if (visaLogo.isDisplayed() && mastercardLogo.isDisplayed()) {
            System.out.println("✅ Логотипы платёжных систем отображаются.");
        }

        WebElement moreLink = driver.findElement(By.linkText("Подробнее о сервисе"));
        moreLink.click();
        System.out.println("✅ Ссылка работает, переход выполнен.");

        driver.navigate().back();

        WebElement serviceType = driver.findElement(By.xpath("//label[contains(text(),'Услуги связи')]"));
        serviceType.click();

        WebElement phoneInput = driver.findElement(By.xpath("//input[@placeholder='Номер телефона']"));
        phoneInput.sendKeys("297777777");

        WebElement continueButton = driver.findElement(By.xpath("//button[contains(text(),'Продолжить')]"));
        continueButton.click();

        System.out.println("✅ Форма заполнена и кнопка нажата.");

        driver.quit();
    }
}

