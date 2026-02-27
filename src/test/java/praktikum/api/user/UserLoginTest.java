package praktikum.api.user;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.api.settings.BaseTest;
import praktikum.api.dto.UserRequest;
import static org.hamcrest.Matchers.*;
import static praktikum.api.settings.TestsData.*;

public class UserLoginTest extends BaseTest {

    @Test
    @DisplayName("Вход под существующим пользователем -> 200")
    public void loginExistingUserSuccessTest() {

        Response createResponse = userSteps.createUser(testUser);
        accessToken = createResponse.path("accessToken");
        Response loginResponse = userSteps.loginUser(testUser);

        loginResponse.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(testUser.getEmail().toLowerCase())) // Страховка. Можно убрать, и без нее работает
                .body("user.name", equalTo(testUser.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Вход с неверным email -> 401")
    public void loginWithWrongEmailFailureTest() {

        Response createResponse = userSteps.createUser(testUser);
        accessToken = createResponse.path("accessToken");

        // Меняем мэйл и логинимся
        UserRequest wrongEmailUser = new UserRequest(
                faker.internet().emailAddress(),
                testUser.getPassword(),
                testUser.getName());
        Response loginResponse = userSteps.loginUser(wrongEmailUser);

        loginResponse.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }

    @Test
    @DisplayName("Вход с неверным паролем -> 401")
    public void loginWithWrongPasswordFailureTest() {
        Response createResponse = userSteps.createUser(testUser);
        accessToken = createResponse.path("accessToken");

        // Меняем пароль и логинимся
        UserRequest wrongPasswordUser = new UserRequest(
                testUser.getEmail(),
                faker.internet().password(),
                testUser.getName());
        Response loginResponse = userSteps.loginUser(wrongPasswordUser);

        loginResponse.then()
                .statusCode(401)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }
}