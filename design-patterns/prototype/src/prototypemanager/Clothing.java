package prototypemanager;

import java.math.BigDecimal;

public class Clothing extends Product{
    private String size;

    protected Clothing(String name, BigDecimal price, String size){
        super(name, price);
        this.size = size;
    }

    private Clothing(Clothing source){
        super(source);
        this.size = source.size;
    }


    @Override
    public Product copy() {
        return new Clothing(this);
    }
}
