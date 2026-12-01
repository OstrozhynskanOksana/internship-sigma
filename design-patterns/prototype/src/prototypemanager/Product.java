package prototypemanager;

import java.math.BigDecimal;
import java.util.*;

public abstract class Product {
    private final String sku;
    private String name;
    private BigDecimal price;
    private final Map<String, String> specs;
    private final List<String> images;


    protected Product(String name, BigDecimal price) {
        this.sku = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.specs = new HashMap<>();
        this.images = new ArrayList<>();
    }

    protected Product(Product source) {
        this.sku = UUID.randomUUID().toString();
        this.name = source.name;
        this.price = source.price;
        this.specs = new HashMap<>(source.specs);
        this.images = new ArrayList<>(source.images);
    }

    public abstract Product copy();

    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public Map<String, String> getSpecs() {
        return specs;
    }
}
