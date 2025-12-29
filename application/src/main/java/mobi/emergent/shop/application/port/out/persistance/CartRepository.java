package mobi.emergent.shop.application.port.out.persistance;

import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.customer.CustomerId;

import java.util.Optional;

public interface CartRepository {
    void save(Cart cart);

    Optional<Cart> findByCustomerId(CustomerId customerId);

    void deleteById(CustomerId customerId);
}
