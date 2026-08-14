package praktikum.api.user;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.settings.BaseTest;
import praktikum.api.dto.UserRequest;
import static org.hamcrest.Matchers.*;
import static praktikum.api.settings.TestsData.*;
import static org.apache.http.HttpStatus.*;

public class UserLoginTest extends BaseTest {

    @Before
    public void setUpUserLoginTest() {
        response = userSteps.createUser(testUser);
    }

    @Test
    @DisplayName("Вход под существующим пользователем -> 200")
    public void loginExistingUserSuccessTest() {

        response.then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .body("user.email", equalTo(testUser.getEmail().toLowerCase())) // Страховка. Можно убрать, и без нее работает
                .body("user.name", equalTo(testUser.getName()))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    @DisplayName("Вход с неверным email -> 401")
    public void loginWithWrongEmailFailureTest() {

        // Меняем мэйл и логинимся
        UserRequest wrongEmailUser = new UserRequest(
                faker.internet().emailAddress(),
                testUser.getPassword(),
                testUser.getName());
        Response wrongMailLoginResponse = userSteps.loginUser(wrongEmailUser);

        wrongMailLoginResponse.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }

    @Test
    @DisplayName("Вход с неверным паролем -> 401")
    public void loginWithWrongPasswordFailureTest() {

        // Меняем пароль и логинимся
        UserRequest wrongPasswordUser = new UserRequest(
                testUser.getEmail(),
                faker.internet().password(),
                testUser.getName());
        Response wrongPasswordloginResponse = userSteps.loginUser(wrongPasswordUser);

        wrongPasswordloginResponse.then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", is(false))
                .body("message", equalTo(ERROR_INVALID_CREDENTIALS));
    }

}