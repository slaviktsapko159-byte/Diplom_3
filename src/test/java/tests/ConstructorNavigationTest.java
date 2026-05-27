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
    @Description("Проверяет, что при клике на раздел 'Булки' активным становится соответствующий таб.")
    public void bunSectionActiveTest() {
        mainPage.clickSauceSection();
        mainPage.clickBunSection();
        assertEquals("Булки", mainPage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("Проверяет, что при клике на раздел 'Соусы' активным становится соответствующий таб.")
    public void sauceSectionActiveTest() {
        mainPage.clickSauceSection();
        assertEquals("Соусы", mainPage.getActiveSectionText());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("Проверяет, что при клике на раздел 'Начинки' активным становится соответствующий таб.")
    public void fillingSectionActiveTest() {
        mainPage.clickFillingSection();
        assertEquals("Начинки", mainPage.getActiveSectionText());
    }
}