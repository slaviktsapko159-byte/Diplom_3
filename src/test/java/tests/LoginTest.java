package ru.yandex.praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.api.clients.UserClient;
import ru.yandex.praktikum.api.generators.UserGenerator;
import ru.yandex.praktikum.api.models.UserModel;
import ru.yandex.praktikum.drivers.WebDriverFactory;
import ru.yandex.praktikum.pages.*;

import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
    private UserClient userClient;
    private UserModel user;
    private String accessToken;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        userClient = new UserClient();

        user = UserGenerator.getRandomUser();
        var createResponse = userClient.createUser(user);
        if (createResponse.statusCode() != SC_OK) {
            throw new RuntimeException("Не удалось создать пользователя через API");
        }
        var loginResponse = userClient.loginUser(user);
        accessToken = loginResponse.then().extract().path("accessToken");
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
        if (accessToken != null) userClient.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт» на главной")
    @Description("Проверяет, что пользователь может войти, нажав кнопку 'Войти в аккаунт' на главной странице.")
    public void loginByMainButtonTest() {
        mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Вход не выполнен", mainPage.isMainPageDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверяет, что пользователь может войти через кнопку 'Личный кабинет' в шапке.")
    public void loginByPersonalAccountTest() {
        mainPage.clickPersonalAccount();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Вход не выполнен", mainPage.isMainPageDisplayed());
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Проверяет, что пользователь может войти, перейдя по ссылке 'Войти' на странице регистрации.")
    public void loginByRegisterLinkTest() {
        driver.get("https://stellarburgers.education-services.ru/register");
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Вход не выполнен", mainPage.isMainPageDisplayed());
    }

    @Test
    @DisplayName("Вход через форму восстановления пароля")
    @Description("Проверяет, что пользователь может войти, перейдя по ссылке 'Войти' на странице восстановления пароля.")
    public void loginByForgotPasswordLinkTest() {
        driver.get("https://stellarburgers.education-services.ru/forgot-password");
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertTrue("Вход не выполнен", mainPage.isMainPageDisplayed());
    }
}