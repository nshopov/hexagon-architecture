package mobi.emergent.shop.adapter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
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

public class QuarkusAppConfig {
    @Inject Instance<CartRepository> cartRepositoryInstance;
    @Inject Instance<ProductRepository> productRepositoryInstance;

    @Produces
    @ApplicationScoped
    GetCartUseCase getCartUseCase() {
        return new GetCartService(cartRepositoryInstance.get());
    }

    @Produces
    @ApplicationScoped
    EmptyCartUseCase emptyCartUseCase () {
        return new EmptyCartService(cartRepositoryInstance.get());
    }

    @Produces
    @ApplicationScoped
    FindProductsUseCase findProductsUseCase() {
        return new FindProductService(productRepositoryInstance.get());
    }

    @Produces
    @ApplicationScoped
    AddToCartUseCase addToCartUseCase() {
        return new AddToCartService(cartRepositoryInstance.get(), productRepositoryInstance.get());
    }
}
