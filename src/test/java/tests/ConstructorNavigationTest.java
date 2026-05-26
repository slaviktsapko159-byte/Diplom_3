package ru.yandex.praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.drivers.WebDriverFactory;
import ru.yandex.praktikum.pages.MainPage;

import static org.junit.Assert.assertEquals;

public class ConstructorNavigationTest {
    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void bunSectionActiveTest() {
        mainPage.clickSauceSection(); // переключаем на соусы
        mainPage.clickBunSection();
        assertEquals("Булки", mainPage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void sauceSectionActiveTest() {
        mainPage.clickSauceSection();
        assertEquals("Соусы", mainPage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void fillingSectionActiveTest() {
        mainPage.clickFillingSection();
        assertEquals("Начинки", mainPage.getActiveSectionText());
    }
}