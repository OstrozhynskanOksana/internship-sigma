package proxygof;

public class Main {
    static void main() {
        ProductService service = new CachingProductProxy(new RealProductService());

        service.getProduct(1L);
        service.getProduct(1L);
        service.getProduct(2L);
        service.getProduct(2L);
    }
}
