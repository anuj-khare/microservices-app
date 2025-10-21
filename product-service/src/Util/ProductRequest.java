package src.Util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;
import src.Model.Product;

import java.math.BigDecimal;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductRequest {
    private String name;
    private String description;
    private BigDecimal prize;

    public Product toProduct(){
        return Product.builder().
                name(this.getName())
                .description(this.getDescription())
                .prize(this.getPrize())
                .build();
    }
}
