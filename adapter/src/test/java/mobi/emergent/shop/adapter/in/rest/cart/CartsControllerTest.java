package mobi.emergent.shop.adapter.in.rest.cart;

import io.restassured.response.Response;
import jakarta.ws.rs.core.Application;
import mobi.emergent.shop.application.port.in.cart.AddToCartUseCase;
import mobi.emergent.shop.application.port.in.cart.EmptyCartUseCase;
import mobi.emergent.shop.application.port.in.cart.GetCartUseCase;
import mobi.emergent.shop.application.port.in.cart.ProdcutNotFoundException;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.cart.NotEnoughItemsInStockException;
import mobi.emergent.shop.model.customer.CustomerId;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;
import org.jboss.resteasy.plugins.server.undertow.UndertowJaxrsServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.TEST_PORT;
import static mobi.emergent.shop.adapter.in.rest.cart.CartsControllerAssertions.assertThatResponseIsCart;
import static mobi.emergent.shop.model.money.TestMoneyFactory.euros;
import static mobi.emergent.shop.model.product.TestProductFactory.createTestProduct;
import static io.restassured.RestAssured.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CartsControllerTest {
    private static final CustomerId TEST_CUSTOMER_ID = new CustomerId(61157);
    private static final Product TEST_PRODUCT_1 = createTestProduct(euros(9, 99));

    private static final AddToCartUseCase addToCartUseCase = mock(AddToCartUseCase.class);
    private static final GetCartUseCase getCartUseCase = mock(GetCartUseCase.class);
    private static final EmptyCartUseCase emptyCartUseCase = mock(EmptyCartUseCase.class);

    private static UndertowJaxrsServer server;

    @BeforeAll
    static void init(){
        server = new UndertowJaxrsServer()
                .setPort(TEST_PORT)
                .start()
                .deploy(
                        new Application(){
                            @Override
                            public Set<Object> getSingletons() {
                                return Set.of(
                                        new AddToCartController(addToCartUseCase),
                                        new GetCartController(getCartUseCase),
                                        new EmptyCartController(emptyCartUseCase));
                            }

                        }
                );
    }

    @AfterAll
    static void stop(){
        server.stop();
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
                        .port(TEST_PORT)
                        .queryParam("productId", productId.value())
                        .queryParam("quantity", quantity)
                        .post("/carts/" + customerId.value() + "/line-items")
                        .then()
                        .extract()
                        .response();


        // Verify
        assertThatResponseIsCart(response, cart);
    }
}
