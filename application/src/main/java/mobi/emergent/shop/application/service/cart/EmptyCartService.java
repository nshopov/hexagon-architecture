package mobi.emergent.shop.application.service.cart;

import mobi.emergent.shop.application.port.in.cart.EmptyCartUseCase;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.model.customer.CustomerId;

import java.util.Objects;

public class EmptyCartService implements EmptyCartUseCase {

    private final CartRepository cartRepository ;

    public EmptyCartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public void emptyCart(CustomerId customerId) {
        Objects.requireNonNull(customerId, "'customerId' cannot be null");
        cartRepository.deleteById(customerId);
    }
}
