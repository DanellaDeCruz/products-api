package uk.ac.westminster.products_api.exception;

// Thrown when no product has the requested id.
// It extends RuntimeException (unchecked), so the service and controller do not need try/catch:
// GlobalExceptionHandler catches it and turns it into a 404 response.
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id){
        super("Product with id " + id + " was not found");
    }
}
