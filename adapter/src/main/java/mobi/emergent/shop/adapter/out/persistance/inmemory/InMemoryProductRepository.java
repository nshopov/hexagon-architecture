package mobi.emergent.shop.adapter.out.persistance.inmemory;

import io.quarkus.arc.lookup.LookupIfProperty;
import jakarta.enterprise.context.ApplicationScoped;
import mobi.emergent.shop.adapter.out.persistance.DemoProducts;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@LookupIfProperty(name = "persistence", stringValue = "inmemory", lookupIfMissing = true)
@ApplicationScoped
public class InMemoryProductRepository implements ProductRepository {
    private final Map<ProductId, Product> products = new ConcurrentHashMap<> ();

    public InMemoryProductRepository() {
        createDemoProducts();
    }

    private void createDemoProducts() {
        DemoProducts.DEMO_PRODUCTS.forEach(this::save);
    }

    @Override
    public List<Product> findByNameAndDescription(String query) {
        String queryLowerCase = query.toLowerCase(Locale.ROOT);

        return products.values().stream()
                .filter(product -> matchesAndQuery(product, queryLowerCase))
                .toList();
    }

    @Override
    public List<Product> findByNameOrDescription(String query) {
        String queryLowerCase = query.toLowerCase(Locale.ROOT);

        return products.values().stream()
                .filter(product -> matchesOrQuery(product, queryLowerCase))
                .toList();
    }

    @Override
    public Optional<Product> findById(ProductId productId) {
        return Optional.ofNullable(products.get(productId));
    }

    @Override
    public void save(Product product) {
        products.put(product.id(), product);
    }

    private boolean matchesOrQuery(Product product, String query) {
        return product.name().toLowerCase(Locale.ROOT).contains(query)
                || product.description().toLowerCase(Locale.ROOT).contains(query);
    }

    private boolean matchesAndQuery(Product product, String query) {
        return product.name().toLowerCase(Locale.ROOT).contains(query)
                && product.description().toLowerCase(Locale.ROOT).contains(query);
    }
}
