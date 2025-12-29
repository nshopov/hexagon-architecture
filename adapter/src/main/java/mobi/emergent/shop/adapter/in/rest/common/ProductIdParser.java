package mobi.emergent.shop.adapter.in.rest.common;

import jakarta.ws.rs.core.Response;
import mobi.emergent.shop.model.product.ProductId;

import static mobi.emergent.shop.adapter.in.rest.common.ControllerCommons.clientErrorException;

public final class ProductIdParser {
    private ProductIdParser() {}

    public static ProductId parseProductId(String stringId) {
        if (stringId == null) throw clientErrorException(Response.Status.BAD_REQUEST, "Missing 'productId'");

        try {
            return new ProductId(stringId);
        } catch (IllegalArgumentException e) {
            throw clientErrorException(Response.Status.BAD_REQUEST, "Invalid 'productId'");
        }
    }
}
