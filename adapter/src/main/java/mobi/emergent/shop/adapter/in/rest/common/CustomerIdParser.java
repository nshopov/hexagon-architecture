package mobi.emergent.shop.adapter.in.rest.common;

import jakarta.ws.rs.core.Response;
import mobi.emergent.shop.model.customer.CustomerId;

import static mobi.emergent.shop.adapter.in.rest.common.ControllerCommons.clientErrorException;

public final class CustomerIdParser {
    private CustomerIdParser() {}

    public static CustomerId parseCustomerId(String stringId){
        try {
            return  new CustomerId(Integer.parseInt(stringId));
        } catch (IllegalArgumentException e) {
            throw clientErrorException(Response.Status.BAD_REQUEST, "Invalid 'customerId'");
        }
    }
}
