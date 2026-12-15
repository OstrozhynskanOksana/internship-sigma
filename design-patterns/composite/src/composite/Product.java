package composite;

public class Product implements CatalogComponent{
    private String name;

    Product(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    @Override
    public int count() {

        return 1;
    }
}
