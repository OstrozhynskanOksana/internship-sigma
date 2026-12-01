package prototypemanager;

import java.math.BigDecimal;

public class Laptop extends Product{

    private int ramGB;

    protected Laptop(String name, BigDecimal price, int ramGB){
        super(name, price);
        this.ramGB = ramGB;

    }
    private Laptop(Laptop source){
        super(source);
        this.ramGB = source.ramGB;

    }


    @Override
    public Product copy() {
        return new Laptop(this);
    }
}
