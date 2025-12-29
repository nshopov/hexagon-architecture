package mobi.emergent.shop.adapter.in.rest.cart;

import mobi.emergent.shop.model.cart.CartLineItem;
import mobi.emergent.shop.model.money.Money;
import mobi.emergent.shop.model.product.Product;

public record CartLineItemWebModel(String productId, String productName, Money price, int quantity) {
    public static CartLineItemWebModel fromDomainModel(CartLineItem lineItem) {
        Product product = lineItem.product();

        return new CartLineItemWebModel(product.id().value(),
                                        product.name(),
                                        product.price(),
                                        lineItem.quantity());
    }
}
