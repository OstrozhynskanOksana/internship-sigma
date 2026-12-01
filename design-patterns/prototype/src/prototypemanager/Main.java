package prototypemanager;

import java.math.BigDecimal;

public class Main {
    static void main() {
        ProductRegistry registry = new ProductRegistry();
        registry.register("home-laptop", new Laptop("HP", new BigDecimal("35000"), 16));
        registry.register("dress", new Clothing("TF", new BigDecimal("4000"), "M"));

        System.out.println(registry.create("home-laptop"));
        System.out.println(registry.create("dress"));
    }
}
