package mobi.emergent.shop.application.service.cart;

import mobi.emergent.shop.application.port.in.cart.AddToCartUseCase;
import mobi.emergent.shop.application.port.in.cart.ProdcutNotFoundException;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.cart.NotEnoughItemsInStockException;
import mobi.emergent.shop.model.customer.CustomerId;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;

import java.util.Objects;

public class AddToCartService implements AddToCartUseCase {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public AddToCartService(CartRepository cartRepository, ProductRepository productRepository){
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @Override
    public Cart addToCart(CustomerId customerId, ProductId productId, int quantity) throws
            ProdcutNotFoundException, NotEnoughItemsInStockException {
        Objects.requireNonNull(customerId, "'customerId' must not be null");
        Objects.requireNonNull(productId, "'productId' must not be null");

        if (quantity < 1) {
            throw new IllegalArgumentException("'quantity' must be greater 0");
        }

        Product product = productRepository.findById(productId).orElseThrow(ProdcutNotFoundException :: new);

        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseGet(() -> new Cart(customerId));

        cart.addProduct(product, quantity);
        cartRepository.save(cart);
        return cart;
    }
}
