package mobi.emergent.shop.adapter.out.persistance.jpa;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import mobi.emergent.shop.adapter.TestProfileWithMySQL;
import mobi.emergent.shop.adapter.out.persistance.AbstractCartRepositoryTest;

@QuarkusTest
@TestProfile(TestProfileWithMySQL.class)
public class JpaCartRepositoryTest extends AbstractCartRepositoryTest { }
