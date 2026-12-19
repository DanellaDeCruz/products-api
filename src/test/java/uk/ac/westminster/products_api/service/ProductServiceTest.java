package uk.ac.westminster.products_api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

//the repository is a Mockito mock, so these tests only check ProductService's own rules,
//not how products are stored
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    private DigitalProduct ebook;
    private PhysicalProduct monitor;

    @BeforeEach
    void setUp(){
        //possible because of constructor injection (Tutorial 7)
        productService = new ProductService(productRepository);
        ebook = new DigitalProduct(1L, "Clean code (E-book)", 100.0, "/downloads/clean-code.pdf", 4.2);
        monitor = new PhysicalProduct(2L, "27-inch Monitor", 200.0, 5.4, "61cm x 41cm x 18cm");
    }

    @Test
    void getAllProductsReturnsWhatTheRepositoryHas(){
        when(productRepository.findAll()).thenReturn(List.of(ebook, monitor));

        assertEquals(2, productService.getAllProducts().size());
    }

    @Test
    void getProductByIdReturnsProductWhenFound(){
        when(productRepository.findById(1L)).thenReturn(Optional.of(ebook));

        assertSame(ebook, productService.getProductById(1L));
    }

    @Test
    void getProductByIdThrowsWhenNotFound(){
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.getProductById(99L));
    }

    @Test
    void deleteProductDeletesWhenFound(){
        when(productRepository.findById(1L)).thenReturn(Optional.of(ebook));

        productService.deleteProduct(1L);

        verify(productRepository).deleteById(1L);
    }

    @Test
    void deleteProductNeverDeletesWhenNotFound(){
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct(99L));
        verify(productRepository, never()).deleteById(any());
    }

    @Test
    void addProductAppliesFifteenPercentToDigitalAndIgnoresClientId(){
        when(productRepository.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        Product saved = productService.addProduct(ebook);

        assertEquals(85.0, ((DigitalProduct) saved).getDiscountedPrice(), 0.001);
        assertNull(saved.getId()); //the service clears the id, the repository assigns a new one
        verify(productRepository).save(ebook);
    }

    @Test
    void addProductAppliesEighteenPercentToPhysical(){
        when(productRepository.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        Product saved = productService.addProduct(monitor);

        assertEquals(164.0, ((PhysicalProduct) saved).getDiscountedPrice(), 0.001);
    }

    @Test
    void findByNameReturnsOnlyMatchingProducts(){
        when(productRepository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = productService.findByName("Monitor");

        assertEquals(1, result.size());
        assertSame(monitor, result.get(0));
    }
}
