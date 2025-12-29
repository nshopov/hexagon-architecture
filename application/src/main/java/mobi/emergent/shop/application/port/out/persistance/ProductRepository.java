package mobi.emergent.shop.application.port.out.persistance;

import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findByNameAndDescription(String query);

    Optional<Product> findById(ProductId productId);

    void save(Product product);

    List<Product> findByNameOrDescription(String query);

}
