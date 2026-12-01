package prototypemanager;

import java.util.HashMap;
import java.util.Map;

public class ProductRegistry {

    final private Map<String, Product> prototypes = new HashMap<>();

    public void register(String key, Product prototype){
        prototypes.put(key, prototype.copy());
    }

    public Product create(String key){
        Product product = prototypes.get(key);

        if(product == null){
            throw new IllegalArgumentException("There is no product " + key);
        }
        return product.copy();
    }
}
