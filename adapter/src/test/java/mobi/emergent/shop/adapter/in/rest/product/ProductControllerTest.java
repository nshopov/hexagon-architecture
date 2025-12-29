package mobi.emergent.shop.adapter.in.rest.product;

import io.restassured.response.Response;
import jakarta.ws.rs.core.Application;
import mobi.emergent.shop.application.port.in.product.FindProductsUseCase;
import mobi.emergent.shop.model.product.Product;
import org.jboss.resteasy.plugins.server.undertow.UndertowJaxrsServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static io.restassured.RestAssured.given;


import static jakarta.ws.rs.core.Response.Status.BAD_REQUEST;
import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.assertThatResponseIsError;
import static mobi.emergent.shop.adapter.in.rest.product.ProductControllerAssertions.assertThatResponseIsProductList;
import static mobi.emergent.shop.model.money.TestMoneyFactory.euros;
import static mobi.emergent.shop.model.product.TestProductFactory.createTestProduct;


import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Set;

import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.TEST_PORT;

public class ProductControllerTest {
    private static UndertowJaxrsServer server;
    private static FindProductsUseCase findProductsUseCase = mock(FindProductsUseCase.class);


    private static final Product TEST_PRODUCT_1 = createTestProduct(euros(19, 99));
    private static final Product TEST_PRODUCT_2 = createTestProduct(euros(25, 99));


    @BeforeAll
    static void init() {
        server = new UndertowJaxrsServer()
                .setPort(TEST_PORT)
                .start()
                .deploy(
                        new Application(){
                            @Override
                            public Set<Object> getSingletons() {
                                return Set.of(new FindProductsController(findProductsUseCase));
                            }
                        }
                );
    }

    @AfterAll
    static void stop(){
        server.stop();
    }

    @BeforeEach
    void resetMocks() {
        Mockito.reset(findProductsUseCase);
    }

    @Test
    void givenAQueryAndListOfProducts_findProducts_requestsProductsViaQueryAndReturnsThem(){
        String searchTerm = "foo";
        List<Product> productList = List.of(TEST_PRODUCT_1, TEST_PRODUCT_2);

        when(findProductsUseCase.findByNameOrDescription(searchTerm)).thenReturn(productList);

        Response response = given()
                .port(TEST_PORT)
                .queryParam("query", searchTerm)
                .get("/products")
                .then().extract().response();

        assertThatResponseIsProductList(response, productList);
    }

    @Test
    void givenANulQuery_findProducts_ReturnsError() {
        Response response = given().port(TEST_PORT)
                .get("/products")
                .then()
                .extract()
                .response();

        assertThatResponseIsError(response, BAD_REQUEST, "Missing 'query'");
    }

    @Test
    void givenATooShortQuery_findProducta_returnsError() {
        String seachTerm = "e";

        when(findProductsUseCase.findByNameOrDescription(seachTerm))
                .thenThrow(IllegalArgumentException.class);

        Response response = given()
                .port(TEST_PORT)
                .queryParam("query", seachTerm)
                .get("/products")
                .then()
                .extract().response();

        assertThatResponseIsError(response, BAD_REQUEST, "Invalid 'query'");
    }
}
