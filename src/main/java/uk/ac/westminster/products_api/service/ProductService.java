package uk.ac.westminster.products_api.service;

import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();
    private  Long nextId = 1L;

    public ProductService(){
        products.add(new DigitalProduct(nextId++, "Clean code (E-book)", 29.99, "/downloads/clean-code.pdf", 4.2));
        products.add(new PhysicalProduct(nextId++, "27-inch Monitor", 249.99, 5.4, "61cm x 41cm x 18cm"));
    }


    public List<Product> getAllProducts(){

        return products;
    }

    public Product addProduct(Product product){

        if(product instanceof DigitalProduct){
            ((DigitalProduct) product).applyDiscount(0.15);
        }else if(product instanceof PhysicalProduct){
            ((PhysicalProduct)product).applyDiscount(0.18);
        }

        product.setId(nextId++);
        products.add(product);
        return product;
    }

    //convert product to stream, then filter then check for the id
    //if nothing matches, throw ProductNotFoundException (GlobalExceptionHandler turns it into a 404)
    public Product getProductById(Long id){
        return products.stream()
                .filter(product->product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(id));

        //option one
//      for(Product product: products){
//            if (product.getId().equals(id)){
//                return product;
//            }
//        }
//      return null;
    }
    public void deleteProduct(Long id){
        getProductById(id); //throws ProductNotFoundException if the id does not exist
        products.removeIf(p->p.getId().equals(id));
    }

    public List<Product> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}

