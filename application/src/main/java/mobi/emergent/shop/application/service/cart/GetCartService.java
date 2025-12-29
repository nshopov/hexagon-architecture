package mobi.emergent.shop.application.service.cart;

import mobi.emergent.shop.application.port.in.cart.GetCartUseCase;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.customer.CustomerId;

import java.util.Objects;

public class GetCartService implements GetCartUseCase {

    private final CartRepository cartRepository;

    public GetCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public Cart getCart(CustomerId customerId) {
        Objects.requireNonNull(customerId, "'customerId' must not be null");

        return  cartRepository
                .findByCustomerId(customerId)
                .orElseGet(() -> new Cart(customerId));
    }
}
