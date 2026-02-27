package praktikum.api.user;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.api.dto.UserRequest;
import praktikum.api.settings.TestsData;
import static org.hamcrest.CoreMatchers.is;

import static io.restassured.RestAssured.given;

public class UserSteps {

    @Step("Создание пользователя: {user.email} / {user.password}")
    public Response createUser(UserRequest user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(TestsData.REGISTER_PATH);
    }

    @Step("Логин пользователя: {user.email} / {user.password}")
    public Response loginUser(UserRequest user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(TestsData.LOGIN_PATH);
    }

    @Step("Удаление пользователя по токену с проверкой 202")
    public void deleteUser(String token) {
        given()
                .header("Authorization", token)
                .when()
                .delete(TestsData.USER_PATH)
                .then()
                .statusCode(202)  // или какой код приходит при успешном удалении?
                .body("success", is(true));
    }
}