package mobi.emergent.shop.adapter.in.rest.cart;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.response.Response;
import mobi.emergent.shop.application.port.in.cart.AddToCartUseCase;
import mobi.emergent.shop.application.port.in.cart.EmptyCartUseCase;
import mobi.emergent.shop.application.port.in.cart.GetCartUseCase;
import mobi.emergent.shop.application.port.in.cart.ProdcutNotFoundException;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.cart.NotEnoughItemsInStockException;
import mobi.emergent.shop.model.customer.CustomerId;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;
import org.junit.jupiter.api.Test;



import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.assertThatResponseIsError;
import static mobi.emergent.shop.adapter.in.rest.cart.CartsControllerAssertions.assertThatResponseIsCart;
import static mobi.emergent.shop.model.money.TestMoneyFactory.euros;
import static mobi.emergent.shop.model.product.TestProductFactory.createTestProduct;
import static io.restassured.RestAssured.given;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static jakarta.ws.rs.core.Response.Status.BAD_REQUEST;
import static jakarta.ws.rs.core.Response.Status.NO_CONTENT;

@QuarkusTest
public class CartsControllerTest {
    private static final CustomerId TEST_CUSTOMER_ID = new CustomerId(61157);
    private static final Product TEST_PRODUCT_1 = createTestProduct(euros(9, 99));
    private static final Product TEST_PRODUCT_2 = createTestProduct(euros(25, 99));

    @InjectMock AddToCartUseCase addToCartUseCase;
    @InjectMock GetCartUseCase getCartUseCase;
    @InjectMock EmptyCartUseCase emptyCartUseCase;

    @Test
    void givenASyntacticallyInvalidCustomerId_getCart_returnsAnError() {
        String customerId = "foo";

        Response response = given().get("/carts/" + customerId).then().extract().response();

        assertThatResponseIsError(response, BAD_REQUEST, "Invalid 'customerId'");
    }

    @Test
    void givenAValidCustomerIdAndACart_getCart_requestsCartFromUseCaseAndReturnsIt()
            throws NotEnoughItemsInStockException {
        CustomerId customerId = TEST_CUSTOMER_ID;

        Cart cart = new Cart(customerId);
        cart.addProduct(TEST_PRODUCT_1, 3);
        cart.addProduct(TEST_PRODUCT_2, 5);

        when(getCartUseCase.getCart(customerId)).thenReturn(cart);

        Response response = given().get("/carts/" + customerId.value()).then().extract().response();

        assertThatResponseIsCart(response, cart);
    }


    @Test
    public void givenSomeTestData_addLineItem_invokesAddToCartUseCaseAndReturnUpdatedCart()
            throws NotEnoughItemsInStockException, ProdcutNotFoundException {

        // Arrange
        CustomerId customerId = TEST_CUSTOMER_ID;
        ProductId productId = TEST_PRODUCT_1.id();
        int quantity = 5;

        Cart cart = new Cart(customerId);
        cart.addProduct(TEST_PRODUCT_1, quantity);
        when(addToCartUseCase.addToCart(customerId, productId, quantity)).thenReturn(cart);

        // Act
        Response response =
                given()
                        .queryParam("productId", productId.value())
                        .queryParam("quantity", quantity)
                        .post("/carts/" + customerId.value() + "/line-items")
                        .then()
                        .extract()
                        .response();
        // Verify
        assertThatResponseIsCart(response, cart);
    }

    @Test
    void givenAnInvalidProductId_addLineItem_returnsAnError() {
        CustomerId customerId = TEST_CUSTOMER_ID;
        String productId = "";
        int quantity = 5;

        Response response =
                given()
                        .queryParam("productId", productId)
                        .queryParam("quantity", quantity)
                        .post("/carts/" + customerId.value() + "/line-items")
                        .then()
                        .extract()
                        .response();

        assertThatResponseIsError(response, BAD_REQUEST, "Invalid 'productId'");
    }

    @Test
    void givenProductNotFound_addLineItem_returnsAnError()
            throws NotEnoughItemsInStockException, ProdcutNotFoundException {
        CustomerId customerId = TEST_CUSTOMER_ID;
        ProductId productId = ProductId.randomProductId();
        int quantity = 5;

        when(addToCartUseCase.addToCart(customerId, productId, quantity))
                .thenThrow(new ProdcutNotFoundException());

        Response response =
                given()
                        .queryParam("productId", productId.value())
                        .queryParam("quantity", quantity)
                        .post("/carts/" + customerId.value() + "/line-items")
                        .then()
                        .extract()
                        .response();

        assertThatResponseIsError(response, BAD_REQUEST, "The requested product does not exist");
    }

    @Test
    void givenNotEnoughItemsInStock_addLineItem_returnsAnError()
            throws NotEnoughItemsInStockException, ProdcutNotFoundException {
        CustomerId customerId = TEST_CUSTOMER_ID;
        ProductId productId = ProductId.randomProductId();
        int quantity = 5;

        when(addToCartUseCase.addToCart(customerId, productId, quantity))
                .thenThrow(new NotEnoughItemsInStockException("Not enough items in stock", 2));

        Response response =
                given()
                        .queryParam("productId", productId.value())
                        .queryParam("quantity", quantity)
                        .post("/carts/" + customerId.value() + "/line-items")
                        .then()
                        .extract()
                        .response();

        assertThatResponseIsError(response, BAD_REQUEST, "Only 2 items in stock");
    }

    @Test
    void givenACustomerId_deleteCart_invokesDeleteCartUseCaseAndReturnsUpdatedCart() {
        CustomerId customerId = TEST_CUSTOMER_ID;

        given().delete("/carts/" + customerId.value()).then().statusCode(NO_CONTENT.getStatusCode());

        verify(emptyCartUseCase).emptyCart(customerId);
    }
}
