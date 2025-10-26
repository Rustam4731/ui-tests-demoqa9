package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;

@Epic("Elements")
@Feature("Buttons")
@Owner("Student Name")
public class ButtonsTests extends BaseTest {

    @Test
    @Story("Тестирование различных типов кликов по кнопкам")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка двойного клика, правого клика и обычного клика по кнопкам")
    public void testDifferentClickTypes() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);

        // Переход на страницу Buttons
        driver.get("https://demoqa.com/buttons");

        // Тест двойного клика
        buttonsPage.doubleClickButton();
        Assert.assertEquals(buttonsPage.getDoubleClickMessage(),
                "You have done a double click",
                "Сообщение двойного клика должно совпадать");

        // Тест правого клика
        buttonsPage.rightClickButton();
        Assert.assertEquals(buttonsPage.getRightClickMessage(),
                "You have done a right click",
                "Сообщение правого клика должно совпадать");

        // Тест обычного клика
        buttonsPage.clickButton();
        Assert.assertEquals(buttonsPage.getDynamicClickMessage(),
                "You have done a dynamic click",
                "Сообщение обычного клика должно совпадать");
    }
}