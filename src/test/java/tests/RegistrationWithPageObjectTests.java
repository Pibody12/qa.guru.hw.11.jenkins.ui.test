package tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static io.qameta.allure.Allure.step;

@Story("Форма регистрации")
public class RegistrationWithPageObjectTests extends TestBase {

    @Test
    @DisplayName("Успешная регистрация")
    void successfulRegistrationTest() {

        step("Открываем страницу с регистрацией", () ->
            registrationPage.openPage()
        );
        step("Заполняем форму", () -> {
            registrationPage
                .setFirstName("Alex")
                .setLastName("Egorov")
                .setEmail("alex@egorov.com")
                .setGender("Other")
                .setUserNumber("1234567890")
                .setDateOfBirth("30", "July", "2008")
                .typeSubjects("Math")
                .selectHobbies("Sports")
                .uploadPicture("1.jpg")
                .setAddress("Some address 1")
                .setState("NCR")
                .setCity("Delhi")
                .submitButtonClick();
        });

        step("Проверка результата регистрации", () -> {
            step("Проверка наличия формы", () -> {
                $(".modal-dialog").should(appear);
                $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
            });
            registrationPage.checkResult("Student Name", "Alex Egorov")
                    .checkResult("Student Email", "alex@egorov.com");});
    }

    @Test
    @DisplayName("Неудачная регистрация")
    void brokenRegistrationTest() {

        step("Открываем страницу с регистрацией", () ->
                registrationPage.openPage());

        step("Заполняем форму", () -> {
            registrationPage
                    .setFirstName("Alex")
                    .setLastName("Egorov")
                    .setGender("Other")
                    .setUserNumber("1234567890");
            $("#submit").click();
        });

        step("Проверка результата регистрации", () -> {
            step("роверка наличия формы", () -> { // or move to pageobject step
                $(".modal-dialog").should(appear);
                $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
            });

            registrationPage.checkResult("Student Name", "Alex Egorov")
                    .checkResult("Student Email", "alex111@egorov.com");
        });
    }
}