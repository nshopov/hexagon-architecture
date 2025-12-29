package mobi.emergent.shop.adapter.in.rest.product;

import mobi.emergent.shop.model.money.Money;
import mobi.emergent.shop.model.product.Product;

public record ProductsInListWebModel(String id, String name, Money price, int itemsInStock) {
    public static ProductsInListWebModel fromDomainModel(Product product) {
        return new ProductsInListWebModel(product.id().value(),
                product.name(),
                product.price(),
                product.itemsInStock());
    }
}
