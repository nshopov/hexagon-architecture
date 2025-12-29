package mobi.emergent.shop.bootstrap;

import io.undertow.Undertow;

import org.jboss.resteasy.plugins.server.undertow.UndertowJaxrsServer;

public class Launcher {
    private UndertowJaxrsServer server;
    private static final int PORT = 8585;

    public static void main(String[] args) {
        new Launcher().startOnPort(PORT);
    }

    private void startOnDefaultPort() {
        server = new UndertowJaxrsServer();
        startServer();
    }

    public void startOnPort(int port){
        server = new UndertowJaxrsServer().setPort(port);
        startServer();
        System.out.println("✅ Server started on port: " + port);
    }

    private void startServer() {
        server.start();
        server.deploy(RestEasyUndertowyShopApplication.class);
    }

    public void stop() {
        server.stop();
    }
}
