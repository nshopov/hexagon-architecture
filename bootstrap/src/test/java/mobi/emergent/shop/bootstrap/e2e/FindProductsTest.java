package mobi.emergent.shop.bootstrap.e2e;

import static io.restassured.RestAssured.given;
import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.TEST_PORT;
import static mobi.emergent.shop.adapter.in.rest.product.ProductControllerAssertions.assertThatResponseIsProductList;
import static mobi.emergent.shop.adapter.out.persistance.DemoProducts.COMPUTER_MONITOR;
import static mobi.emergent.shop.adapter.out.persistance.DemoProducts.MONITOR_DESK_MOUNT;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

public class FindProductsTest extends EndToEndTest {
    @Test
    void givenTestProductsAreInQuery_findProducts_returnsMatchingProducts() {
        String searchTerm = "monitor";

        Response response = given()
                .port(TEST_PORT)
                .queryParam("query", searchTerm)
                .get("/products")
                .then()
                .extract()
                .response();

        JsonPath json = response.jsonPath();

        assertThatResponseIsProductList(response, List.of(COMPUTER_MONITOR, MONITOR_DESK_MOUNT));
    }
}
