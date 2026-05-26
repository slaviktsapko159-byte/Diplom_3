package ru.yandex.praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.api.clients.UserClient;
import ru.yandex.praktikum.api.models.UserModel;
import ru.yandex.praktikum.drivers.WebDriverFactory;
import ru.yandex.praktikum.pages.LoginPage;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.RegisterPage;

import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegistrationTest {
    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private UserClient userClient;
    private String createdEmail;
    private String createdPassword;

    @Before
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        userClient = new UserClient();
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
        if (createdEmail != null && createdPassword != null) {
            UserModel tempUser = new UserModel(createdEmail, createdPassword, null);
            var loginResp = userClient.loginUser(tempUser);
            if (loginResp.statusCode() == SC_OK) {
                String token = loginResp.then().extract().path("accessToken");
                userClient.deleteUser(token);
            }
        }
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Регистрация нового пользователя через UI, проверка через API и UI страницы логина")
    public void successfulRegistrationTest() {
        String email = "test" + System.currentTimeMillis() + "@yandex.ru";
        String password = "123456";
        String name = "Тест";
        createdEmail = email;
        createdPassword = password;

        mainPage.clickPersonalAccount();
        loginPage.clickRegisterLink();
        registerPage.register(name, email, password);

        // 1. Проверяем через API, что пользователь создан
        UserModel tempUser = new UserModel(email, password, null);
        var loginResponse = userClient.loginUser(tempUser);
        assertEquals("Пользователь не был создан", SC_OK, loginResponse.statusCode());

        // 2. Проверяем, что UI перешёл на страницу логина (кнопка "Войти" видна)
        assertTrue("После регистрации не открыта страница логина", loginPage.isLoginPageDisplayed());
    }

    @Test
    @DisplayName("Ошибка для некорректного пароля (менее 6 символов)")
    public void shortPasswordErrorTest() {
        String email = "test" + System.currentTimeMillis() + "@yandex.ru";
        String password = "12345";
        String name = "Тест";

        mainPage.clickPersonalAccount();
        loginPage.clickRegisterLink();
        registerPage.register(name, email, password);
        String error = registerPage.getErrorMessage();
        assertTrue("Ошибка не появилась или текст неверный", error.contains("Некорректный пароль"));
    }
}