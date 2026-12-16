package proxygof;

public class RealProductService implements ProductService{
    @Override
    public Product getProduct(Long id) {
        System.out.println("Real: Getting product from DB.... " + id);
        return new Product(id, "Product " + id);
    }
}
