package mobi.emergent.shop.adapter.out.persistance;

import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.cart.CartLineItem;
import mobi.emergent.shop.model.cart.NotEnoughItemsInStockException;
import mobi.emergent.shop.model.customer.CustomerId;
import mobi.emergent.shop.model.product.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.text.html.Option;

import static org.assertj.core.api.Assertions.assertThat;


import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static mobi.emergent.shop.model.money.TestMoneyFactory.euros;
import static mobi.emergent.shop.model.product.TestProductFactory.createTestProduct;

public abstract class AbstractCartRepositoryTest {
    @Inject Instance<ProductRepository> productRepositoryInstance;
    @Inject Instance<CartRepository> cartRepositoryInstance;

    private CartRepository cartRepository;
    private ProductRepository productRepository;

    private static final Product TEST_PRODUCT_1 = createTestProduct(euros(19,99));
    private static final Product TEST_PRODUCT_2 = createTestProduct(euros(1,49));
    private static final AtomicInteger CUSTOMER_ID_SEQUENCE_GENERATOR = new AtomicInteger();

    @BeforeEach
    void initRepositories() {
        cartRepository = cartRepositoryInstance.get();
        persistTestProducts();
    }

    private void persistTestProducts() {
        productRepository = productRepositoryInstance.get();
        productRepository.save(TEST_PRODUCT_1);
        productRepository.save(TEST_PRODUCT_2);
    }

    private static CustomerId createUniqueCustomerId() {
        return new CustomerId(CUSTOMER_ID_SEQUENCE_GENERATOR.incrementAndGet());
    }

    @Test
    void givenACustomerIdForWhichNoCartIsPersisted_findByCustomerId_returnsAnEmptyOptional() {
        CustomerId customerId = createUniqueCustomerId();

        Optional<Cart> cart = cartRepository.findByCustomerId(customerId);

        assertThat(cart).isEmpty();
    }

    @Test
    void givenPersistedCartWithProduct_findByCustomerId_returnsTheAppropriateCart() throws NotEnoughItemsInStockException {
        CustomerId customerId = createUniqueCustomerId();

        Cart persistedCart = new Cart(customerId);
        persistedCart.addProduct(TEST_PRODUCT_1, 1);
        cartRepository.save(persistedCart);

        Optional<Cart> cart = cartRepository.findByCustomerId(customerId);
        assertThat(cart).isNotEmpty();
        assertThat(cart.get().id()).isEqualTo(customerId);
        assertThat(cart.get().lineItems().get(0).product()).isEqualTo(TEST_PRODUCT_1);
        assertThat(cart.get().lineItems().get(0).quantity()).isEqualTo(1);
    }

    @Test
    void givenExistingCartWithProduct_andGivenANewCartForTheSameCustomer_saveCart_overwritesTheExistingCart() throws NotEnoughItemsInStockException {
        CustomerId customerId = createUniqueCustomerId();

        Cart existingCart = new Cart(customerId);
        existingCart.addProduct(TEST_PRODUCT_1, 1);
        cartRepository.save(existingCart);

        Cart newCart = new Cart(customerId);
        newCart.addProduct(TEST_PRODUCT_2, 2);
        cartRepository.save(newCart);

        Optional<Cart> aCart = cartRepository.findByCustomerId(customerId);
        assertThat(aCart).isNotEmpty();
        assertThat(aCart.get().id()).isEqualTo(customerId);
        assertThat(aCart.get().lineItems()).hasSize(1);
        assertThat(aCart.get().lineItems().get(0).product()).isEqualTo(TEST_PRODUCT_2);
        assertThat(aCart.get().lineItems().get(0).quantity()).isEqualTo(2);
    }

    @Test
    void givenExistingCartWithProduct_addProductAndSaveCart_updatesTheExistingCart() throws NotEnoughItemsInStockException {
        CustomerId customerId = createUniqueCustomerId();

        Cart existingCart = new Cart(customerId);
        existingCart.addProduct(TEST_PRODUCT_1, 1);
        cartRepository.save(existingCart);

        existingCart = cartRepository.findByCustomerId(customerId).orElseThrow();
        existingCart.addProduct(TEST_PRODUCT_2, 2);
        cartRepository.save(existingCart);

        Optional<Cart> cart = cartRepository.findByCustomerId(customerId);
        assertThat(cart).isNotEmpty();
        assertThat(cart.get().id()).isEqualTo(customerId);
        assertThat(cart.get().lineItems())
                .map(CartLineItem::product)
                .containsExactlyInAnyOrder(TEST_PRODUCT_1, TEST_PRODUCT_2);
    }


    @Test
    void givenExistingCart_deleteByCustomerId_deletesTheCart() {
        CustomerId customerId = createUniqueCustomerId();

        Cart existingCart = new Cart(customerId);
        cartRepository.save(existingCart);

        assertThat(cartRepository.findByCustomerId(customerId)).isNotEmpty();

        cartRepository.deleteById(customerId);

        assertThat(cartRepository.findByCustomerId(customerId)).isEmpty();
    }

    @Test
    void givenNotExistingCart_deleteByCustomerId_doesNothing() {
        CustomerId customerId = createUniqueCustomerId();
        assertThat(cartRepository.findByCustomerId(customerId)).isEmpty();

        cartRepository.deleteById(customerId);

        assertThat(cartRepository.findByCustomerId(customerId)).isEmpty();
    }
}
