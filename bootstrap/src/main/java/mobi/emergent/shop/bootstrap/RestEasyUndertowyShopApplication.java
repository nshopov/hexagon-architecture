package mobi.emergent.shop.bootstrap;

import jakarta.persistence.EntityManagerFactory;
import jakarta.ws.rs.core.Application;
import mobi.emergent.shop.adapter.in.rest.cart.AddToCartController;
import mobi.emergent.shop.adapter.in.rest.cart.EmptyCartController;
import mobi.emergent.shop.adapter.in.rest.cart.GetCartController;
import mobi.emergent.shop.adapter.in.rest.product.FindProductsController;
import mobi.emergent.shop.adapter.out.persistance.inmemory.InMemoryCartRepository;
import mobi.emergent.shop.adapter.out.persistance.inmemory.InMemoryProductRepository;
import mobi.emergent.shop.adapter.out.persistance.jpa.EntityManagerFactoryFactory;
import mobi.emergent.shop.adapter.out.persistance.jpa.JpaCartRepository;
import mobi.emergent.shop.adapter.out.persistance.jpa.JpaProductRepository;
import mobi.emergent.shop.application.port.in.cart.AddToCartUseCase;
import mobi.emergent.shop.application.port.in.cart.EmptyCartUseCase;
import mobi.emergent.shop.application.port.in.cart.GetCartUseCase;
import mobi.emergent.shop.application.port.in.product.FindProductsUseCase;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.application.service.cart.AddToCartService;
import mobi.emergent.shop.application.service.cart.EmptyCartService;
import mobi.emergent.shop.application.service.cart.GetCartService;
import mobi.emergent.shop.application.service.product.FindProductService;

import java.util.Set;

public class RestEasyUndertowyShopApplication extends Application {
    private CartRepository cartRepository;
    private ProductRepository productRepository;

    @Override
    public Set<Object> getSingletons(){
        initPersistanceAdapters();
        return Set.of(
                addToCartController(),
                getCartController(),
                emptyCartController(),
                findProductsController()
        );
    }

    private FindProductsController findProductsController() {
        FindProductsUseCase findProductUseCase = new FindProductService(productRepository);
        return new FindProductsController(findProductUseCase);
    }

    private EmptyCartController emptyCartController() {
        EmptyCartUseCase emptyCartUseCase = new EmptyCartService(cartRepository);
        return new EmptyCartController(emptyCartUseCase);
    }

    private GetCartController getCartController() {
        GetCartUseCase getCartUseCase = new GetCartService(cartRepository);
        return new GetCartController(getCartUseCase);
    }

    private AddToCartController addToCartController() {
        AddToCartUseCase addToCartUseCase = new AddToCartService(cartRepository, productRepository);
        return new AddToCartController(addToCartUseCase);
    }

    private void initPersistanceAdapters() {
        String persistence = System.getProperty("persistence", "inmemory");

        switch (persistence) {
            case "inmemory" -> initInMemoryAdapters();
            case "mysql" -> initMySqlAdapters();
            default -> throw new IllegalArgumentException(
                    "Invalid 'persistence' property: '%s' (allowed: 'inmemory', 'mysql')"
                            .formatted(persistence));
        }
    }


    private void initInMemoryAdapters() {
        cartRepository = new InMemoryCartRepository();
        productRepository = new InMemoryProductRepository();
    }

    private void initMySqlAdapters() {
        EntityManagerFactory entityManagerFactory = EntityManagerFactoryFactory.createMySqlEntityManagerFactory(
                "jdbc:mysql://localhost:3306/shop",
                "root",
                "test");

        cartRepository = new JpaCartRepository(entityManagerFactory);
        productRepository = new JpaProductRepository(entityManagerFactory);
    }
}
