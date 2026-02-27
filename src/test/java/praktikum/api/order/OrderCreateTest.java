package praktikum.api.order;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.settings.BaseTest;
import static org.hamcrest.Matchers.*;
import static praktikum.api.settings.TestsData.*;

public class OrderCreateTest extends BaseTest {

    private OrderSteps orderSteps;

    @Before
    public void setUpOrderTest() {

        orderSteps = new OrderSteps();

        // Создание пользователя для авторизации, получение токена для удаления
        Response createResponse = userSteps.createUser(testUser);
        accessToken = createResponse.path("accessToken");
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами-> 200")
    public void createOrderWithAuthSuccessTest() {
        Response response = orderSteps.createOrder(VALID_INGREDIENTS, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", notNullValue());

    }

    @Test
    @DisplayName("Создание заказа с авторизацией и одним ингредиентом -> 200")
    public void createOrderWithSingleIngredientSuccessTest() {
        Response response = orderSteps.createOrder(SINGLE_INGREDIENT, accessToken);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации с ингредиентами-> 200")
    public void createOrderWithoutAuthSuccessTest() {
        Response response = orderSteps.createOrder(VALID_INGREDIENTS, null);

        response.then()
                .statusCode(200)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", nullValue()); // проверяем что owner = null
    }

    @Test
    @DisplayName("Создание заказа с авторизацией без ингредиентов -> 400")
    public void createOrderWithNoIngredientsFailureTest() {
        Response response = orderSteps.createOrder(null, accessToken);

        response.then()
                .statusCode(400)
                .body("success", is(false))
                .body("message", equalTo(ERROR_NO_INGREDIENTS));
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и неверным хешем ингредиента -> 500")
    public void createOrderWithInvalidIngredientHashFailureTest() {
        Response response = orderSteps.createOrder(INVALID_INGREDIENTS, accessToken);

        response.then()
                .statusCode(500);
    }
}