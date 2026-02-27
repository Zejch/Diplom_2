package praktikum.api.user;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.api.settings.BaseTest;
import praktikum.api.dto.UserRequest;
import static org.hamcrest.Matchers.*;
import static praktikum.api.settings.TestsData.*;

public class UserCreateTest extends BaseTest {

    @Test
    @DisplayName("Создание уникального пользователя -> 200")
    public void createUniqueUserSuccessTest() {
        Response response = userSteps.createUser(testUser);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("user.email", equalTo(testUser.getEmail().toLowerCase())) // Страховка. Можно убрать, и без нее работает
                .body("user.name", equalTo(testUser.getName()));

        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Создание уже существующего пользователя -> 403")
    public void createExistingUserFailureTest() {

        // Создаем пользователя первый раз
        Response firstResponse = userSteps.createUser(testUser);
        accessToken = firstResponse.path("accessToken");

        // Пытаемся создать того же пользователя
        Response secondResponse = userSteps.createUser(testUser);

        secondResponse.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo(ERROR_USER_EXISTS));
    }

    @Test
    @DisplayName("Создание пользователя без email -> 403")
    public void createUserWithoutEmailFailureTest() {
        UserRequest userWithoutEmail = new UserRequest(
                null,
                testUser.getPassword(),
                testUser.getName()
        );

        Response response = userSteps.createUser(userWithoutEmail);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }

    @Test
    @DisplayName("Создание пользователя без пароля -> 403")
    public void createUserWithoutPasswordFailureTest() {
        UserRequest userWithoutPassword = new UserRequest(
                testUser.getEmail(),
                null,
                testUser.getName()
        );

        Response response = userSteps.createUser(userWithoutPassword);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }

    @Test
    @DisplayName("Создание пользователя без имени -> 403")
    public void createUserWithoutNameFailureTest() {
        UserRequest userWithoutName = new UserRequest(
                testUser.getEmail(),
                testUser.getPassword(),
                null
        );

        Response response = userSteps.createUser(userWithoutName);

        response.then()
                .statusCode(403)
                .body("success", is(false))
                .body("message", equalTo(ERROR_REQUIRED_FIELD));
    }
}