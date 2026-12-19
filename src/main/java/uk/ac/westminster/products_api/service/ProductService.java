package uk.ac.westminster.products_api.service;

import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    //depends on the interface, not on InMemoryProductRepository
    private final ProductRepository productRepository;

    //constructor injection: Spring passes in the ProductRepository bean.
    //no @Autowired needed because there is only one constructor
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product addProduct(Product product){

        if(product instanceof DigitalProduct){
            ((DigitalProduct) product).applyDiscount(0.15);
        }else if(product instanceof PhysicalProduct){
            ((PhysicalProduct)product).applyDiscount(0.18);
        }

        //a POST always creates a new product, so ignore any id the client sent
        product.setId(null);
        return productRepository.save(product);
    }

    //if nothing matches, throw ProductNotFoundException (GlobalExceptionHandler turns it into a 404)
    public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id){
        getProductById(id); //throws ProductNotFoundException if the id does not exist
        productRepository.deleteById(id);
    }

    public List<Product> findByName(String name) {
        return productRepository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
