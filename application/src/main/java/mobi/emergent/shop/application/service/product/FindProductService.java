package mobi.emergent.shop.application.service.product;

import mobi.emergent.shop.application.port.in.product.FindProductsUseCase;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.product.Product;

import java.util.List;
import java.util.Objects;

public class FindProductService implements FindProductsUseCase {
    private final ProductRepository productRepository;

    public FindProductService(ProductRepository repo) {
        this.productRepository = repo;
    }

    @Override
    public List<Product> findByNameOrDescription(String query) {
        Objects.requireNonNull(query, "'query' must not be null");

        if (query.length() < 2 ) {
            throw new IllegalArgumentException("'query' must be at least 2 characters");
        }

        return productRepository.findByNameOrDescription(query);
    }
}
