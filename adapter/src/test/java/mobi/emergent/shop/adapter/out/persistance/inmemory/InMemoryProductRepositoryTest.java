package mobi.emergent.shop.adapter.out.persistance.inmemory;

import mobi.emergent.shop.adapter.out.persistance.AbstractProductRepositoryTest;

public class InMemoryProductRepositoryTest extends AbstractProductRepositoryTest<InMemoryProductRepository> {
    @Override
    protected InMemoryProductRepository createProductRepository() {
        return new InMemoryProductRepository();
    }
}
