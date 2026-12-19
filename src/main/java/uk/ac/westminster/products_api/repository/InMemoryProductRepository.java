package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Keeps products in a List in memory. This is now the only class that knows how products are stored.
// @Repository makes Spring create one instance and inject it wherever a ProductRepository is needed.
@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){
        save(new DigitalProduct(null, "Clean code (E-book)", 29.99, "/downloads/clean-code.pdf", 4.2));
        save(new PhysicalProduct(null, "27-inch Monitor", 249.99, 5.4, "61cm x 41cm x 18cm"));
    }

    @Override
    public List<Product> findAll(){
        //return a copy so callers cannot change the stored list directly
        return new ArrayList<>(products);
    }

    @Override
    public Optional<Product> findById(Long id){
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    @Override
    public Product save(Product product){
        //a new product has no id yet, so give it the next one
        if(product.getId() == null){
            product.setId(nextId++);
        }else{
            //an existing product is being updated, so remove the old copy first
            deleteById(product.getId());
        }
        products.add(product);
        return product;
    }

    @Override
    public void deleteById(Long id){
        products.removeIf(product -> product.getId().equals(id));
    }
}
