package mobi.emergent.shop.adapter.out.persistance.jpa;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import mobi.emergent.shop.adapter.TestProfileWithMySQL;
import mobi.emergent.shop.adapter.out.persistance.AbstractProductRepositoryTest;

@QuarkusTest
@TestProfile(TestProfileWithMySQL.class)
public class JpaProductRepositoryTest extends AbstractProductRepositoryTest {}
