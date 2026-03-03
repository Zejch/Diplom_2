package praktikum.api.order;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.api.dto.OrderRequest;
import java.util.List;
import static io.restassured.RestAssured.given;
import static praktikum.api.settings.TestsData.ORDERS_PATH;

public class OrderSteps {

    @Step("Создание заказа (авторизован: {token != null ? 'да' : 'нет'})")
    public Response createOrder(List<String> ingredients, String token) {

        OrderRequest orderRequest = new OrderRequest(ingredients);

        // Универсальный определитель типа. Вместо RequestSpecification.
        var request = given()
                .header("Content-type", "application/json")
                .body(orderRequest);

        // Если есть токен- добавляем еще хэдер
        if (token != null) {
            request.header("Authorization", token);
        }

        return request.when().post(ORDERS_PATH);
    }
}