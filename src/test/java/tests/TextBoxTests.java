package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TextBoxPage;

@Epic("Elements")
@Feature("Text Box")
@Owner("Student Name")
public class TextBoxTests extends BaseTest {

    @Test
    @Story("Успешное заполнение формы Text Box")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка успешной отправки формы Text Box с валидными данными")
    public void testSubmitValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        // Переход на страницу Text Box
        driver.get("https://demoqa.com/text-box");

        // Заполнение формы
        textBoxPage.fillForm(
                "Иван Иванов",
                "ivan@example.com",
                "Текущий адрес 123",
                "Постоянный адрес 456"
        );

        // Отправка формы
        textBoxPage.submitForm();

        // Проверки
        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "Результат должен отображаться");
        Assert.assertTrue(textBoxPage.getOutputName().contains("Иван Иванов"), "Имя должно совпадать");
        Assert.assertTrue(textBoxPage.getOutputEmail().contains("ivan@example.com"), "Email должен совпадать");
    }

    @Test
    @Story("Валидация email в форме Text Box")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверка валидации неверного email в форме Text Box")
    public void testInvalidEmailValidation() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        // Переход на страницу Text Box
        driver.get("https://demoqa.com/text-box");

        // Заполнение формы с невалидным email
        textBoxPage.fillForm(
                "Иван Иванов",
                "invalid-email",
                "Текущий адрес 123",
                "Постоянный адрес 456"
        );

        // Отправка формы
        textBoxPage.submitForm();

        // Проверка валидации email
        Assert.assertTrue(textBoxPage.isEmailValidationErrorDisplayed(),
                "Должна отображаться ошибка валидации email");
    }
}