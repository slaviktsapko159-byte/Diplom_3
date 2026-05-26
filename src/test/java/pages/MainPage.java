package ru.yandex.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    private final By loginButtonMain = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text()='Конструктор']");
    private final By logoButton = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");

    private final By bunSection = By.xpath(".//span[text()='Булки']/parent::div");
    private final By sauceSection = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingSection = By.xpath(".//span[text()='Начинки']/parent::div");

    private final By activeSection = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]");
    private final By mainHeader = By.xpath(".//h1[text()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Кликнуть на кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonMain)).click();
    }

    @Step("Кликнуть на 'Личный кабинет'")
    public void clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Кликнуть на 'Конструктор'")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Кликнуть на логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logoButton)).click();
    }

    @Step("Кликнуть на раздел 'Булки'")
    public void clickBunSection() {
        wait.until(ExpectedConditions.elementToBeClickable(bunSection)).click();
    }

    @Step("Кликнуть на раздел 'Соусы'")
    public void clickSauceSection() {
        wait.until(ExpectedConditions.elementToBeClickable(sauceSection)).click();
    }

    @Step("Кликнуть на раздел 'Начинки'")
    public void clickFillingSection() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingSection)).click();
    }

    @Step("Получить название активного раздела")
    public String getActiveSectionText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(activeSection));
        return driver.findElement(activeSection).getText();
    }

    @Step("Проверить, что главная страница загружена (отображается заголовок)")
    public boolean isMainPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}