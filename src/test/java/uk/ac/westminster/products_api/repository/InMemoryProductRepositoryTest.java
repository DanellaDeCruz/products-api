package uk.ac.westminster.products_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp(){
        //a plain object, no Spring needed. It starts with the two sample products (ids 1 and 2)
        repository = new InMemoryProductRepository();
    }

    @Test
    void startsWithTwoSampleProducts(){
        assertEquals(2, repository.findAll().size());
    }

    @Test
    void saveGivesNewProductTheNextId(){
        Product saved = repository.save(new DigitalProduct(null, "Java Book", 40.0, "/d/java.pdf", 2.0));

        assertEquals(3L, saved.getId());
        assertTrue(repository.findById(3L).isPresent());
    }

    @Test
    void saveWithExistingIdReplacesInsteadOfAddingTwice(){
        repository.save(new DigitalProduct(1L, "Clean code (2nd edition)", 35.0, "/d/clean2.pdf", 5.0));

        assertEquals(2, repository.findAll().size());
        assertEquals("Clean code (2nd edition)", repository.findById(1L).get().getName());
    }

    @Test
    void findByIdReturnsEmptyForMissingId(){
        assertTrue(repository.findById(99L).isEmpty());
    }

    @Test
    void deleteByIdRemovesTheProduct(){
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void findAllReturnsACopy(){
        //changing the returned list must not change what is stored
        repository.findAll().clear();

        assertEquals(2, repository.findAll().size());
    }
}
