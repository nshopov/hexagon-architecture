package mobi.emergent.shop.adapter.out.persistance.jpa;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jakarta.persistence.EntityManagerFactory;
import mobi.emergent.shop.adapter.TestProfileWithMySQL;
import mobi.emergent.shop.adapter.out.persistance.AbstractCartRepositoryTest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.utility.DockerImageName;

@QuarkusTest
@TestProfile(TestProfileWithMySQL.class)
public class JpaCartRepositoryTest extends AbstractCartRepositoryTest { }
