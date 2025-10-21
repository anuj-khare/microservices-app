package src.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import src.Model.Product;

@Repository
public interface ProductRepositoy extends MongoRepository<Product, String> {
}
