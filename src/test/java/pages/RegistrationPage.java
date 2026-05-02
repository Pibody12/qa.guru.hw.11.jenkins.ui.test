package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.components.CalendarComponent;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationPage {
    private SelenideElement firstNameInput = $("#firstName"),
            lastNameInput = $("#lastName"),
            userEmailInput = $("#userEmail"),
            genderWrapper = $("#genterWrapper"),
            userNumberInput = $("#userNumber"),
            calendarInput = $("#dateOfBirthInput"),
            subjectsInput = $("#subjectsInput"),
            uploadPicture = $("#uploadPicture"),
            addressInput = $("#currentAddress"),
            stateSelect= $("#state"),
            stateCityContainer = $("#stateCity-wrapper"),
            citySelect = $("#city"),
            submitButton = $("#submit");

    CalendarComponent calendarComponent = new CalendarComponent();

    @Step("Открытие формы регистрации")
    public RegistrationPage openPage() {
        open("/automation-practice-form");
        $(".practice-form-wrapper").shouldHave(text("Student Registration Form"));
        executeJavaScript("""
        document.getElementById('fixedban')?.remove();
        document.querySelector('footer')?.remove();
        """);

        return this;
    }

    @Step("Вводим имя \"{value}\"")
    public RegistrationPage setFirstName(String value) {
        firstNameInput.setValue(value);

        return this;
    }

    @Step("Вводим фамилию \"{value}\"")
    public RegistrationPage setLastName(String value) {
        lastNameInput.setValue(value);

        return this;
    }

    @Step("Вводим почту \"{value}\"")
    public RegistrationPage setEmail(String value) {
        userEmailInput.setValue(value);

        return this;
    }

    @Step("Указываем гендер \"{value}\"")
    public RegistrationPage setGender(String value) {
        genderWrapper.$(byText(value)).click();

        return this;
    }

    @Step("Вводим фномер телефона \"{value}\"")
    public RegistrationPage setUserNumber(String value) {
        userNumberInput.setValue(value);

        return this;
    }

    @Step("Указываем дату рождения {day} {month} {year}")
    public RegistrationPage setDateOfBirth(String day, String month, String year) {
        calendarInput.click();
        calendarComponent.setDate(day, month, year);

        return this;
    }

    @Step("Выбираем предмет")
    public RegistrationPage typeSubjects(String value) {
        subjectsInput
                .setValue(value)
                .pressEnter();

        return this;
    }

    @Step("ВЫбираем хобби")
    public RegistrationPage selectHobbies(String value) {
        $(byText(value)).click();

        return this;
    }

    @Step("Загружаем фото")
    public RegistrationPage uploadPicture(String value) {
        uploadPicture.uploadFromClasspath("Img/" + value);

        return this;
    }

    @Step("Вводим адрес дома")
    public RegistrationPage setAddress(String value) {
        addressInput.setValue(value);

        return this;
    }

    public RegistrationPage scrollPage() {
        executeJavaScript("window.scrollBy(0, 500);");

        return this;
    }

    @Step("Выбираем штат")
    public RegistrationPage setState(String value) {
        stateSelect.click();
        stateCityContainer.$(byText(value)).click();

        return this;
    }

    @Step("Выбираем город")
    public RegistrationPage setCity(String value) {
        citySelect.click();
        stateCityContainer.$(byText(value)).click();

        return this;
    }

    @Step("Отправляем форму")
    public RegistrationPage submitButtonClick() {
        submitButton.click();

        return this;
    }

    @Step("Проверяем, что поле \"{key}\" содерджит результат \"{value}\"")
    public RegistrationPage checkResult(String key, String value) {
        $(".table-responsive").$(byText(key)).parent()
                .shouldHave(text(value));

        return this;
    }
}