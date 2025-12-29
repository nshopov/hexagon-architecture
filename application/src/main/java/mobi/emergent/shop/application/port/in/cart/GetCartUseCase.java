package mobi.emergent.shop.application.port.in.cart;

import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.customer.CustomerId;

public interface GetCartUseCase {
    Cart getCart(CustomerId customerId);
}
