package mobi.emergent.shop.adapter.in.rest.cart;

import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.money.Money;

import java.util.List;

public record CartWebModel(List<CartLineItemWebModel> lineItems, int numberOfItems, Money subTotal) {
    public static CartWebModel fromDomainModel(Cart cart) {
        return new CartWebModel(
                cart.lineItems().stream().map(CartLineItemWebModel::fromDomainModel).toList(),
                cart.numberOfItems(),
                cart.subTotal()
        );
    }
}
