package mobi.emergent.shop.model.cart;

import mobi.emergent.shop.model.customer.CustomerId;

import java.util.concurrent.ThreadLocalRandom;

public class TestCartFactory {
    public static Cart emptyCartForRandomCustomer() {
        var customer = new CustomerId(ThreadLocalRandom.current().nextInt(1_000_000));
        return new Cart(customer);
    }
}
