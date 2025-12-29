package mobi.emergent.shop.adapter.out.persistance.jpa;

import mobi.emergent.shop.model.money.Money;
import mobi.emergent.shop.model.product.Product;
import mobi.emergent.shop.model.product.ProductId;

import java.util.Currency;
import java.util.List;
import java.util.Optional;

public class ProductMapper {
    private ProductMapper() {}

    static ProductJpaEntity toJpaEntity(Product product){
        ProductJpaEntity productJpaEntity = new ProductJpaEntity();

        productJpaEntity.setId(product.id().value());
        productJpaEntity.setName(product.name());
        productJpaEntity.setDescription(product.description());
        productJpaEntity.setPriceCurrency(product.price().currency().getCurrencyCode());
        productJpaEntity.setPriceAmount(product.price().amount());
        productJpaEntity.setItemsInStock(product.itemsInStock());

        return productJpaEntity;
    }

    static Optional<Product> toModelEntityOptional(ProductJpaEntity jpaEntity) {
        return Optional.ofNullable(jpaEntity).map(ProductMapper::toModelEntity);
    }

    static Product toModelEntity(ProductJpaEntity jpaEntity) {
        return  new Product(
                new ProductId(jpaEntity.getId()),
                jpaEntity.getName(),
                jpaEntity.getDescription(),
                new Money(
                        Currency.getInstance(jpaEntity.getPriceCurrency()),
                        jpaEntity.getPriceAmount()
                ),
                jpaEntity.getItemsInStock()
        );
    }

    static List<Product> toModelEntities(List<ProductJpaEntity> jpaEntities) {
        return jpaEntities.stream().map(ProductMapper::toModelEntity).toList();
    }
}
