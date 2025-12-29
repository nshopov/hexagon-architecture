package mobi.emergent.shop.application.port.in.cart;

import mobi.emergent.shop.model.customer.CustomerId;

public interface EmptyCartUseCase {
    void emptyCart(CustomerId customerId);
}
