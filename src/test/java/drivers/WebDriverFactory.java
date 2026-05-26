package ru.yandex.praktikum.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverFactory {
    private static final String BROWSER = System.getProperty("browser", "chrome");
    private static final String YANDEX_DRIVER_PATH = "C:\\WebDriver\\yandexdriver.exe";
    private static final String YANDEX_BINARY_PATH = "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe";

    public static WebDriver getDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver;
        if ("chrome".equalsIgnoreCase(BROWSER)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
        } else if ("yandex".equalsIgnoreCase(BROWSER)) {
            System.setProperty("webdriver.chrome.driver", YANDEX_DRIVER_PATH);
            options.setBinary(YANDEX_BINARY_PATH);
            driver = new ChromeDriver(options);
        } else {
            throw new RuntimeException("Browser not supported: " + BROWSER);
        }
        driver.manage().window().maximize();
        return driver;
    }
}
