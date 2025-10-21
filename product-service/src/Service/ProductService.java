package src.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import src.Model.Product;
import src.Repository.ProductRepositoy;
import src.Util.ProductRequest;
import src.Util.ProductResponse;

@Service
public class ProductService {

    @Autowired
    ProductRepositoy productRepositoy;
    public ProductResponse createProduct(ProductRequest productRequest) {
        return productRepositoy.save(productRequest.toProduct()).generateProductResponse();
    }
}
