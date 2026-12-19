package uk.ac.westminster.products_api.controller;

import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Long id){
//        return new Product(id,"Laptop", 999.999);
//    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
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
