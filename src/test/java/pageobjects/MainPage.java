package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private WebDriver driver;

    // Локаторы элементов

    private By orderButtonInHeader = By.cssSelector(".Button_Button__ra12g");
    private By orderButtonInFooter = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    private By cookieConsentBanner = By.className("App_CookieConsent__1yUIN");
    private By firstQuestionHeading = By.id("accordion__heading-0");
    private By secondQuestionHeading = By.id("accordion__heading-1");
    private By thirdQuestionHeading = By.id("accordion__heading-2");
    private By fourthQuestionHeading = By.id("accordion__heading-3");
    private By fifthQuestionHeading = By.id("accordion__heading-4");
    private By sixthQuestionHeading = By.id("accordion__heading-5");
    private By seventhQuestionHeading = By.id("accordion__heading-6");
    private By eighthQuestionHeading = By.id("accordion__heading-7");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAccordion(int questionNumber) {
        switch (questionNumber) {
            case 1:
                scrollToElement(driver.findElement(firstQuestionHeading));
                driver.findElement(firstQuestionHeading).click();
                break;
            case 2:
                scrollToElement(driver.findElement(secondQuestionHeading));
                driver.findElement(secondQuestionHeading).click();
                break;
            case 3:
                scrollToElement(driver.findElement(thirdQuestionHeading));
                driver.findElement(thirdQuestionHeading).click();
                break;
            case 4:
                scrollToElement(driver.findElement(fourthQuestionHeading));
                driver.findElement(fourthQuestionHeading).click();
                break;
            case 5:
                scrollToElement(driver.findElement(fifthQuestionHeading));
                driver.findElement(fifthQuestionHeading).click();
                break;
            case 6:
                scrollToElement(driver.findElement(sixthQuestionHeading));
                driver.findElement(sixthQuestionHeading).click();
                break;
            case 7:
                scrollToElement(driver.findElement(seventhQuestionHeading));
                driver.findElement(seventhQuestionHeading).click();
                break;
            case 8:
                scrollToElement(driver.findElement(eighthQuestionHeading));
                driver.findElement(eighthQuestionHeading).click();
                break;
            default:
                throw new IllegalArgumentException("Invalid question number");
        }
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }


    public void clickHeaderOrderButton() {
        driver.findElement(orderButtonInHeader).click();
    }

    public void clickFooterOrderButton() {
        driver.findElement(orderButtonInFooter).click();
    }

    public void closeCookieConsent() {
        WebElement consent = driver.findElement(cookieConsentBanner);
        if (consent.isDisplayed()) {
            consent.findElement(By.cssSelector("button")).click();
        }
    }
}

