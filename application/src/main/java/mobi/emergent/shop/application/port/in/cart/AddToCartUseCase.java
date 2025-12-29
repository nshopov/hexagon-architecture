package mobi.emergent.shop.application.port.in.cart;

import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.cart.NotEnoughItemsInStockException;
import mobi.emergent.shop.model.customer.CustomerId;
import mobi.emergent.shop.model.product.ProductId;

public interface AddToCartUseCase {
    Cart addToCart(CustomerId customerId, ProductId productId, int quantity) throws
            ProdcutNotFoundException, NotEnoughItemsInStockException;
}
