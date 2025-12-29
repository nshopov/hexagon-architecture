package mobi.emergent.shop.adapter.out.persistance.jpa;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import mobi.emergent.shop.model.product.ProductId;

import java.math.BigDecimal;

@Entity
@Table(name="Product")
@Getter
@Setter
public class ProductJpaEntity {
    @Id private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String priceCurrency;

    @Column(nullable = false)
    private BigDecimal priceAmount;

    private int itemsInStock;
}