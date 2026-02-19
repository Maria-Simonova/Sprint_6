package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderRentalPage {
    private WebDriver driver;

    // Локаторы элементов
    private By deliveryDate = By.cssSelector("input[placeholder='* Когда привезти самокат']");
    private By rentalPeriod = By.className("Dropdown-placeholder"); // срок аренды
    private By scooterColorCheckbox = By.id("grey");
    private By commentField = By.cssSelector("input[placeholder='Комментарий для курьера']");
    private By placeOrderButton = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");
    private By confirmOrderButton = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");
    private By orderNumber = By.className("Order_Text__2broi");

    public OrderRentalPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setDate(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDate));
        dateInput.sendKeys(date);
        dateInput.sendKeys("\n");
    }

    public void selectRentalPeriod(String period) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement rentalPeriodElement = wait.until(ExpectedConditions.elementToBeClickable(rentalPeriod));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", rentalPeriodElement);
        rentalPeriodElement.click();

        // Выбираем нужное количество дней
        WebElement periodOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + period + "']")));
        periodOption.click();
    }

    public void selectColor(String color) {
        driver.findElement(By.id(color)).click();
    }

    public void setComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        driver.findElement(placeOrderButton).click();
    }

    public void clickConfirmButton() {
        driver.findElement(confirmOrderButton).click();
    }

    public String getOrderNumber() {
        return driver.findElement(orderNumber).getText();
    }

    public By getScooterColorCheckbox() {
        return scooterColorCheckbox;
    }

    public void setScooterColorCheckbox(By scooterColorCheckbox) {
        this.scooterColorCheckbox = scooterColorCheckbox;
    }
}

