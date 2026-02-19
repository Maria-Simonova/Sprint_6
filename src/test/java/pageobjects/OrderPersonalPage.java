package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPersonalPage {
    private WebDriver driver;

    // Локаторы элементов
    private By firstNameInput = By.cssSelector("input[placeholder='* Имя']");
    private By lastNameInput = By.cssSelector("input[placeholder='* Фамилия']");
    private By addressDeliveryField = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");
    private By metroStationField = By.cssSelector("input[placeholder='* Станция метро']");
    private By phoneNumberField = By.cssSelector("input[placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");

    public OrderPersonalPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddressDelivery(String address) {
        driver.findElement(addressDeliveryField).sendKeys(address);
    }

    public void setMetroStation(String metro) {
        WebElement metroInput = driver.findElement(metroStationField);
        metroInput.click(); // Поле ввода станции метро
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement metroOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + metro + "']")));
        metroOption.click(); // Выбор станции из выпадающего списка
    }

    public void setPhone(String phone) {
        driver.findElement(phoneNumberField).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public By getPhoneNumberField() {
        return phoneNumberField;
    }

    public void setPhoneNumberField(By phoneNumberField) {
        this.phoneNumberField = phoneNumberField;
    }
}
