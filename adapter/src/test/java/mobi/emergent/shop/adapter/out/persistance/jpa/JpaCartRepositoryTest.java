package mobi.emergent.shop.adapter.out.persistance.jpa;

import jakarta.persistence.EntityManagerFactory;
import mobi.emergent.shop.adapter.out.persistance.AbstractCartRepositoryTest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.utility.DockerImageName;

public class JpaCartRepositoryTest extends AbstractCartRepositoryTest<JpaCartRepository, JpaProductRepository> {
    private static MySQLContainer<?> mysql;
    private static EntityManagerFactory entityManagerFactory;

    @BeforeAll
    static void startDatabase() {
        mysql = new MySQLContainer<>(DockerImageName.parse("mysql:8.0"));
        mysql.start();

        entityManagerFactory = EntityManagerFactoryFactory.createMySqlEntityManagerFactory(
                mysql.getJdbcUrl(),
                "root",
                "test"
        );
    }

    @Override
    protected JpaCartRepository createCartRepository() {
        return new JpaCartRepository(entityManagerFactory);
    }

    @Override
    protected JpaProductRepository createProductRepository() {
        return new JpaProductRepository(entityManagerFactory);
    }

    @AfterAll
    static void stopDatabase(){
        entityManagerFactory.close();
        mysql.stop();
    }
}
