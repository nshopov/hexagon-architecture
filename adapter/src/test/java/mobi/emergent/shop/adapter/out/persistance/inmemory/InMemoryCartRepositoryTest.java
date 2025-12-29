package mobi.emergent.shop.adapter.out.persistance.inmemory;

import mobi.emergent.shop.adapter.out.persistance.AbstractCartRepositoryTest;
import mobi.emergent.shop.adapter.out.persistance.AbstractProductRepositoryTest;

public class InMemoryCartRepositoryTest extends AbstractCartRepositoryTest<InMemoryCartRepository, InMemoryProductRepository> {
    @Override
    protected InMemoryCartRepository createCartRepository() {
        return new InMemoryCartRepository();
    }

    @Override
    protected InMemoryProductRepository createProductRepository() {
        return new InMemoryProductRepository();
    }
}
