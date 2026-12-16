package proxygof;

import java.util.HashMap;
import java.util.Map;

public class CachingProductProxy implements ProductService{
    private final ProductService target;
    private final Map<Long, Product> cache = new HashMap<>();

    public CachingProductProxy(ProductService target) {
        this.target = target;
    }

    @Override
    public Product getProduct(Long id) {
        if (cache.containsKey(id)) {
            System.out.println("Proxy: Getting from cache.... " + id);
            return cache.get(id);
        }

        Product product = target.getProduct(id);
        cache.put(id, product);
        return product;
    }
}
