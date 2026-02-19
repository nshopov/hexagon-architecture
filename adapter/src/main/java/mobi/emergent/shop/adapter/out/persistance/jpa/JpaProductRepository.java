package mobi.emergent.shop.adapter.out.persistance.jpa;

import io.quarkus.arc.lookup.LookupIfProperty;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import mobi.emergent.shop.adapter.out.persistance.DemoProducts;
import mobi.emergent.shop.application.port.out.persistance.ProductRepository;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@LookupIfProperty(name = "persistence", stringValue = "mysql")
public class JpaProductRepository implements ProductRepository {
    private final EntityManagerFactory entityManagerFactory;

    public JpaProductRepository(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
        createDemoProducts();
    }

    private void createDemoProducts() {
        DemoProducts.DEMO_PRODUCTS.forEach(this::save);
    }


    @Override
    public List<Product> findByNameAndDescription(String query) {
        return List.of();
    }

    @Override
    public Optional<Product> findById(ProductId productId) {
        try(EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            ProductJpaEntity jpaEntity = entityManager.find(ProductJpaEntity.class, productId.value());
            return ProductMapper.toModelEntityOptional(jpaEntity);
        }
    }

    @Override
    public void save(Product product) {
        try(EntityManager entityManager = entityManagerFactory.createEntityManager()){
            entityManager.getTransaction().begin();
            entityManager.merge(ProductMapper.toJpaEntity(product));
            entityManager.getTransaction().commit();
        }
    }

    @Override
    public List<Product> findByNameOrDescription(String queryString) {
        try(EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            TypedQuery<ProductJpaEntity> typedQuery = entityManager.createQuery(
                    "from ProductJpaEntity where name like :query or description like :query", ProductJpaEntity.class
            ).setParameter("query", "%" + queryString + "%");

            List<ProductJpaEntity> entities = typedQuery.getResultList();
            return ProductMapper.toModelEntities(entities);
        }
    }
}
