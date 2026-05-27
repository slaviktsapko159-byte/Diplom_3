# Diplom_3 – UI автотесты для Stellar Burgers

## Описание проекта
Автотесты для проверки пользовательского интерфейса веб‑приложения [Stellar Burgers](https://stellarburgers.education-services.ru/).  
Тестируются:
- Регистрация пользователя (успешная / ошибка короткого пароля)
- Вход через 4 способа (главная, личный кабинет, форма регистрации, форма восстановления пароля)
- Переходы по разделам конструктора (Булки / Соусы / Начинки)

## Технологии
| Технология           | Версия   |
|----------------------|----------|
| Java                 | 11       |
| Maven                | 3.9.0+   |
| JUnit                | 4.13.2   |
| Selenium WebDriver   | 4.16.1   |
| WebDriverManager     | 5.6.3    |
| Allure               | 2.20.1   |
| Lombok               | 1.18.30  |
| REST Assured         | 5.3.0    | (для API‑вспомогательных вызовов)

## Настройка окружения
- Установите JDK 11 (например, Amazon Corretto 11)
- Установите IntelliJ IDEA Community Edition
- Установите плагин Lombok в IDEA и включите аннотационную обработку (`Settings → Build → Compiler → Annotation Processors → Enable annotation processing`)

## Запуск тестов
```bash
mvn clean test