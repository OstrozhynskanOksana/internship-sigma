package composite;

import java.util.ArrayList;
import java.util.List;

public class Category implements CatalogComponent{
    private List<CatalogComponent> children = new ArrayList<>();
    private String name;

    Category(String name){
        this.name = name;
    }

    public Category add(CatalogComponent child){
        children.add(child);
        return this;
    }

    public void remove(CatalogComponent child){
        children.remove(child);
    }

    public String getName(){
        return name;
    }

    @Override
    public int count() {
        int count = 0;

        for(CatalogComponent child : children){
           count += child.count();
        }

        return count;

    }
}
