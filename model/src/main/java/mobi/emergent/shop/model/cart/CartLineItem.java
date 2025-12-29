package mobi.emergent.shop.model.cart;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import mobi.emergent.shop.model.money.Money;
import mobi.emergent.shop.model.product.Product;

@Getter
@Accessors(fluent = true)
@RequiredArgsConstructor
@AllArgsConstructor
public class CartLineItem {
    private final Product product;
    private int quantity;

    public void increaseQuantityBy(int augend, int itemsInStock)
            throws NotEnoughItemsInStockException {
        if (augend < 1) throw new IllegalArgumentException("You should add at least one item!");

        int newQuantity = quantity + augend;
        if (itemsInStock < newQuantity)
            throw new NotEnoughItemsInStockException(("Product %s has less items in stock (%d) "
                            + "than the requested total quantity (%d)")
                            .formatted(product.id(), product.itemsInStock(), newQuantity), product.itemsInStock());

        this.quantity = newQuantity;
    }

    public Money subTotal() {
        return product.price().multiply(quantity);
    }
}
