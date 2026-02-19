package mobi.emergent.shop.adapter.out.persistance;

import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.product.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



import static org.assertj.core.api.Assertions.assertThat;


import java.util.List;

public abstract class AbstractProductRepositoryTest {
    @Inject Instance<ProductRepository> productRepositoryInstance;

    private ProductRepository productRepository;


    @BeforeEach
    void initRepository() {
        productRepository = productRepositoryInstance.get();
    }

    @Test
    void givenTestProducts_findByNameOrDescription_returnMatchingProducts() {
        String query = "monitor";

        List<Product> products = productRepository.findByNameOrDescription(query);

        assertThat(products)
                .containsExactlyInAnyOrder(
                    DemoProducts.COMPUTER_MONITOR,
                    DemoProducts.MONITOR_DESK_MOUNT
                );
    }
}
