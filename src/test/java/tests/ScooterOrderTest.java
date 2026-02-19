package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pageobjects.MainPage;
import pageobjects.OrderPersonalPage;
import pageobjects.OrderRentalPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ScooterOrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPersonalPage orderPersonalPage;
    private OrderRentalPage orderRentalPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru/");

        mainPage = new MainPage(driver);
        orderPersonalPage = new OrderPersonalPage(driver);
        orderRentalPage = new OrderRentalPage(driver);

        mainPage.closeCookieConsent();
    }

    @ParameterizedTest
    @MethodSource("orderDataProvider")
    void testOrderFlow(String name, String surname, String address, String metro,
                       String phone, String date, String rentalPeriod, String color,
                       String comment, String buttonType) {

        // Кликнуть по кнопке "заказать"
        if ("top".equals(buttonType)) {
            mainPage.clickHeaderOrderButton();
        } else if ("bottom".equals(buttonType)) {
            mainPage.clickFooterOrderButton();
        }

        // Заполнить форму с личными данными
        orderPersonalPage.setFirstName(name);
        orderPersonalPage.setLastName(surname);
        orderPersonalPage.setAddressDelivery(address);
        orderPersonalPage.setMetroStation(metro);
        orderPersonalPage.setPhone(phone);
        orderPersonalPage.clickNextButton();

        // Заполнить форму с информацией о заказе
        orderRentalPage.setDate(date);
        orderRentalPage.selectRentalPeriod(rentalPeriod);
        orderRentalPage.selectColor(color);
        orderRentalPage.setComment(comment);
        orderRentalPage.clickOrderButton();
        orderRentalPage.clickConfirmButton();

        // Проверить результат
        String orderNumberText = orderRentalPage.getOrderNumber();
        assertTrue(orderNumberText.contains("Номер заказа"), "Текст не содержит номер заказа");
    }

    static Stream<Arguments> orderDataProvider() {
        return Stream.of(
                Arguments.of(
                        "Фродо", "Бэггинс", "ул. Пушкина-Колотушкина, 13",
                        "Пушкинская", "+79502199057",
                        "31.03.2026", "семеро суток", "grey",
                        "На связи", "top"
                ),
                Arguments.of(
                        "Григорий", "Распутин", "ул. Гороховая, 64",
                        "Бульвар Рокоссовского", "+79997654321",
                        "30.12.2026", "сутки", "grey",
                        "Звонок не работает", "bottom"
                )
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}