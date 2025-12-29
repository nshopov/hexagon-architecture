package mobi.emergent.shop.adapter.out.persistance.inmemory;

import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.customer.CustomerId;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCartRepository implements CartRepository {
    private final Map<CustomerId, Cart> carts = new ConcurrentHashMap<>();

    @Override
    public void save(Cart cart) {
        carts.put(cart.id(), cart);
    }

    @Override
    public Optional<Cart> findByCustomerId(CustomerId customerId) {
        return Optional.ofNullable(carts.get(customerId));
    }

    @Override
    public void deleteById(CustomerId customerId) {
        carts.remove(customerId);
    }
}
