package src.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import src.Util.ProductRequest;
import src.Util.ProductResponse;

import java.math.BigDecimal;

@Document(value = "product")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal prize;

    public ProductResponse generateProductResponse(){
        return ProductResponse.builder()
                .name(this.name)
                .description(this.description)
                .prize(this.prize)
                .build();
    }
}
