package uk.ac.westminster.products_api.model;

public interface Discountable {
    //can have only constants not fields()
    //All public methods are abstract. (implicitly public and abstract)

    public abstract void applyDiscount (double rate);

}
