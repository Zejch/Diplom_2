package praktikum.api.order;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.settings.BaseTest;
import static org.hamcrest.Matchers.*;
import static praktikum.api.settings.TestsData.*;
import static org.apache.http.HttpStatus.*;

public class OrderCreateTest extends BaseTest {

    private OrderSteps orderSteps;

    @Before
    public void setUpOrderCreateTest() {

        // Создание юзера и забор токена для тестов заказов с авторизацией
        orderSteps = new OrderSteps();
        response = userSteps.createUser(testUser);
        accessToken = response.path("accessToken");
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами-> 200")
    public void createOrderWithAuthSuccessTest() {

        Response orderResponse = orderSteps.createOrder(VALID_INGREDIENTS, accessToken);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", notNullValue());

    }

    @Test
    @DisplayName("Создание заказа с авторизацией и одним ингредиентом -> 200")
    public void createOrderWithSingleIngredientSuccessTest() {

        Response orderResponse = orderSteps.createOrder(SINGLE_INGREDIENT, accessToken);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации с ингредиентами-> 200")
    public void createOrderWithoutAuthSuccessTest() {

        Response orderResponse = orderSteps.createOrder(VALID_INGREDIENTS, null);
        orderResponse.then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .body("name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.owner", nullValue()); // проверяем что owner = null
    }

    @Test
    @DisplayName("Создание заказа с авторизацией без ингредиентов -> 400")
    public void createOrderWithNoIngredientsFailureTest() {

        Response orderResponse = orderSteps.createOrder(null, accessToken);
        orderResponse.then()
                .statusCode(SC_BAD_REQUEST)
                .body("success", is(false))
                .body("message", equalTo(ERROR_NO_INGREDIENTS));
    }

    @Test
    @DisplayName("Создание заказа с авторизацией и неверным хешем ингредиента -> 500")
    public void createOrderWithInvalidIngredientHashFailureTest() {

        Response orderResponse = orderSteps.createOrder(INVALID_INGREDIENTS, accessToken);
        orderResponse.then()
                .statusCode(SC_INTERNAL_SERVER_ERROR);
    }
}