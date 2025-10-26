package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "output")
    private WebElement outputDiv;

    @FindBy(id = "name")
    private WebElement outputName;

    @FindBy(id = "email")
    private WebElement outputEmail;

    @FindBy(css = ".mr-2#email")
    private WebElement invalidEmailFeedback;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить форму Text Box: имя = {fullName}, email = {email}")
    public void fillForm(String fullName, String email, String currentAddress, String permanentAddress) {
        type(fullNameInput, fullName);
        type(emailInput, email);
        type(currentAddressInput, currentAddress);
        type(permanentAddressInput, permanentAddress);
    }

    @Step("Нажать кнопку Submit")
    public void submitForm() {
        click(submitButton);
    }

    @Step("Проверить отображение результата")
    public boolean isOutputDisplayed() {
        return outputDiv.isDisplayed();
    }

    @Step("Получить результат имени")
    public String getOutputName() {
        waitForVisibility(outputName);
        return outputName.getText();
    }

    @Step("Получить результат email")
    public String getOutputEmail() {
        return outputEmail.getText();
    }

    @Step("Проверить валидацию email")
    public boolean isEmailValidationErrorDisplayed() {
        return invalidEmailFeedback.isDisplayed();
    }
}