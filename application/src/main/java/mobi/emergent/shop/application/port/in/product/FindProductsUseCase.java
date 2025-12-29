package mobi.emergent.shop.application.port.in.product;

import mobi.emergent.shop.model.product.Product;
import java.util.List;

public interface FindProductsUseCase {
    List<Product> findByNameOrDescription(String query);
}
