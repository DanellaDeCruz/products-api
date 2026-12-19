package uk.ac.westminster.products_api.controller;

import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.service.ProductService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProductController {

    //final: set once in the constructor and never changed
    private final ProductService productService;

    //constructor injection instead of @Autowired on the field.
    //a unit test can now call new ProductController(someService) directly
    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    //no null check needed here: if the id is missing the service throws ProductNotFoundException
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

    @GetMapping("/search")
    public List <Product> search(@RequestParam String name){
        return productService.findByName(name);
    }
}
