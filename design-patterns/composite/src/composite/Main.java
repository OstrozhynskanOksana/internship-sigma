package composite;

public class Main {
    static void main() {
        Category phones = new Category("Phones")
                .add(new Product("iPhone 15"));

        Category laptops = new Category("Laptops")
                .add(new Product("MacBook Pro 14"))
                .add(new Product("Dell XPS 13"));

        Category pc = new Category("PC")
                .add(new Product("iMac 24"))
                .add(new Product("Mac mini"))
                .add(new Product("Lenovo Legion Tower 5"));

        Category computers = new Category("Computers")
                .add(laptops)
                .add(pc)
                .add(new Product("USB-C Hub"));

        Category electronics = new Category("Electronics")
                .add(phones)
                .add(computers);

        System.out.println(electronics.count());
        System.out.println(computers.count());
        System.out.println(laptops.count());


    }
}
