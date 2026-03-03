package praktikum.api.settings;

import com.github.javafaker.Faker;
import io.qameta.allure.junit4.DisplayName;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import praktikum.api.dto.UserRequest;
import praktikum.api.user.UserSteps;
import io.restassured.response.Response;
import static org.apache.http.HttpStatus.SC_OK;

public class BaseTest {
    protected Faker faker;
    protected UserSteps userSteps;
    protected UserRequest testUser;
    protected String accessToken;
    protected Response response;

    @BeforeClass
    public static void setUpBaseClass() {
        RestAssured.baseURI = TestsData.BASE_URL;

        // Логирование запросов-ответов в консоль для отладки и в Allure. Можно отключить ненужное
        RestAssured.filters(
                new RequestLoggingFilter(),
                new ResponseLoggingFilter(),
                new AllureRestAssured()
        );
    }

    @Before
    @DisplayName("Подготовка тестового юзера")
    public void setUpBase() {

        response = null;      // Страховочное обнуление, необязательно
        accessToken = null;

        faker = new Faker();
        userSteps = new UserSteps();

        testUser = new UserRequest(
                faker.internet().emailAddress(),
                faker.internet().password(6, 10),
                faker.name().username()
        );
    }

    @After
    @DisplayName("Удаление тестового юзера")
    public void tearDownBase() {
        if (response != null && response.statusCode() == SC_OK) {
            accessToken = response.path("accessToken");
            userSteps.deleteUser(accessToken);
        }
    }
}