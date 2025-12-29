package mobi.emergent.shop.model.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;
import mobi.emergent.shop.model.money.Money;

@Data
@Accessors(fluent = true)
@AllArgsConstructor
public class Product {
    private final ProductId id;
    private String name;
    private String description;
    private Money price;
    private int itemsInStock;
}
