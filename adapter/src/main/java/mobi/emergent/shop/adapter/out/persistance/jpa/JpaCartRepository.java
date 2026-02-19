package mobi.emergent.shop.adapter.out.persistance.jpa;

import io.quarkus.arc.lookup.LookupIfProperty;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import mobi.emergent.shop.application.port.out.persistance.CartRepository;
import mobi.emergent.shop.model.cart.Cart;
import mobi.emergent.shop.model.customer.CustomerId;

import java.util.Optional;

@ApplicationScoped
@LookupIfProperty(name = "persistence", stringValue = "mysql")
public class JpaCartRepository implements CartRepository {
    private final EntityManagerFactory entityanagerFactory;

    public JpaCartRepository(EntityManagerFactory entityManagerFactory){
        this.entityanagerFactory = entityManagerFactory;
    }

    @Override
    public void save(Cart cart) {
        try (EntityManager entityManager = entityanagerFactory.createEntityManager()) {
            entityManager.getTransaction().begin();
            entityManager.merge(CartMapper.toJpaEntity(cart));
            entityManager.getTransaction().commit();
        }
    }

    @Override
    public Optional<Cart> findByCustomerId(CustomerId customerId) {
        try (EntityManager entityManager = entityanagerFactory.createEntityManager()){
            CartJpaEntity cartJpaEntity = entityManager.find(CartJpaEntity.class, customerId.value());
            return CartMapper.toModelEntityOptional(cartJpaEntity);
        }
    }

    @Override
    public void deleteById(CustomerId customerId) {
        try(EntityManager entityManager = entityanagerFactory.createEntityManager()) {
            EntityTransaction txn = entityManager.getTransaction();
            txn.begin();;
            CartJpaEntity cartJpaEntity = entityManager.find(CartJpaEntity.class, customerId.value());

            if (cartJpaEntity != null) {
                entityManager.remove(cartJpaEntity);
            }

            txn.commit();
        }
    }
}
