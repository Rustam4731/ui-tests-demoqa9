package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ButtonsPage extends BasePage {

    @FindBy(id = "doubleClickBtn")
    private WebElement doubleClickButton;

    @FindBy(id = "rightClickBtn")
    private WebElement rightClickButton;

    @FindBy(xpath = "//button[text()='Click Me']")
    private WebElement clickMeButton;

    @FindBy(id = "doubleClickMessage")
    private WebElement doubleClickMessage;

    @FindBy(id = "rightClickMessage")
    private WebElement rightClickMessage;

    @FindBy(id = "dynamicClickMessage")
    private WebElement dynamicClickMessage;

    public ButtonsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Выполнить двойной клик по кнопке")
    public void doubleClickButton() {
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClickButton).perform();
    }

    @Step("Выполнить правый клик по кнопке")
    public void rightClickButton() {
        Actions actions = new Actions(driver);
        actions.contextClick(rightClickButton).perform();
    }

    @Step("Выполнить обычный клик по кнопке")
    public void clickButton() {
        click(clickMeButton);
    }

    @Step("Получить сообщение двойного клика")
    public String getDoubleClickMessage() {
        waitForVisibility(doubleClickMessage);
        return doubleClickMessage.getText();
    }

    @Step("Получить сообщение правого клика")
    public String getRightClickMessage() {
        waitForVisibility(rightClickMessage);
        return rightClickMessage.getText();
    }

    @Step("Получить сообщение обычного клика")
    public String getDynamicClickMessage() {
        waitForVisibility(dynamicClickMessage);
        return dynamicClickMessage.getText();
    }
}