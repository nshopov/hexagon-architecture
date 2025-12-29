package mobi.emergent.shop.adapter.in.rest.product;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mobi.emergent.shop.application.port.in.product.FindProductsUseCase;
import mobi.emergent.shop.model.product.Product;

import static mobi.emergent.shop.adapter.in.rest.common.ControllerCommons.clientErrorException;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class FindProductsController {
    private final FindProductsUseCase findProductUseCase;

    public FindProductsController(FindProductsUseCase findProductUseCase) {
        this.findProductUseCase = findProductUseCase;
    }

    @GET
    public List<ProductsInListWebModel> findProducts(@QueryParam("query") String query){
        if (query == null) throw clientErrorException(Response.Status.BAD_REQUEST, "Missing 'query'");

        List<Product> products;

        try {
            products = findProductUseCase.findByNameOrDescription(query);
        } catch (IllegalArgumentException e) {
            throw clientErrorException(Response.Status.BAD_REQUEST, "Invalid 'query'");
        }

        return products.stream()
                .map(ProductsInListWebModel::fromDomainModel)
                .toList();
    }
}
