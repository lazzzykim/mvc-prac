package hello.productservice.domain.product;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepository {

    private static final Map<Long, Product> store = new HashMap<>();
    private static Long sequence = 0L;

    public Product save(Product product) {
        product.setId(sequence++);
        store.put(product.getId(), product);
        return product;
    }

    public Product findById(Long id) {
        return store.get(id);
    }

    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    public void update(Long id, Product product) {
        Product findProduct = findById(id);
        findProduct.setProductName(product.getProductName());
        findProduct.setPrice(product.getPrice());
        findProduct.setQuantity(product.getQuantity());
    }

    public void cleanStore() {
        store.clear();
    }
}
