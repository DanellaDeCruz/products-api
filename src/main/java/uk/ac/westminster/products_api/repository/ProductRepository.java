package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.Product;

import java.util.List;
import java.util.Optional;

// The contract for storing products: it says WHAT storage can do, not HOW.
// ProductService depends on this interface, so the storage can be swapped
// (e.g. for a database) without changing the service or controller.
public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    void deleteById(Long id);
}
