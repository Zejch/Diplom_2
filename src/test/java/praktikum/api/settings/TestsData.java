package praktikum.api.settings;

import java.util.Arrays;
import java.util.List;

public class TestsData {

    // URL и ручки
    public static final String BASE_URL = "https://stellarburgers.education-services.ru";
    public static final String REGISTER_PATH = "/api/auth/register";
    public static final String LOGIN_PATH = "/api/auth/login";
    public static final String USER_PATH = "/api/auth/user";
    public static final String INGREDIENTS_PATH = "/api/ingredients";
    public static final String ORDERS_PATH = "/api/orders";

    // Сообщения об ошибках
    public static final String ERROR_USER_EXISTS = "User already exists";
    public static final String ERROR_REQUIRED_FIELD = "Email, password and name are required fields";
    public static final String ERROR_INVALID_CREDENTIALS = "email or password are incorrect";
    public static final String ERROR_NO_INGREDIENTS = "Ingredient ids must be provided";

    // Ингредиенты для тестов
    public static final List<String> VALID_INGREDIENTS = Arrays.asList(
            "61c0c5a71d1f82001bdaaa6d",  // Флюоресцентная булка R2-D3
            "61c0c5a71d1f82001bdaaa6f",  // Мясо бессмертных моллюсков Protostomia
            "61c0c5a71d1f82001bdaaa72"   // Соус Spicy-X
    );

    public static final List<String> SINGLE_INGREDIENT = Arrays.asList(
            "61c0c5a71d1f82001bdaaa6d"   // только булка
    );

    public static final List<String> INVALID_INGREDIENTS = Arrays.asList(
            "invalid_id_123"
    );

}