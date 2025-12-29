package mobi.emergent.shop.bootstrap.e2e;

import mobi.emergent.shop.bootstrap.Launcher;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import static mobi.emergent.shop.adapter.in.rest.HttpTestCommons.TEST_PORT;

public abstract class EndToEndTest {
    private static Launcher launcher;

    @BeforeAll
    static void init() {
        launcher = new Launcher();
        launcher.startOnPort(TEST_PORT);
    }

    @AfterAll
    static void stop(){
        launcher.stop();
    }
}
