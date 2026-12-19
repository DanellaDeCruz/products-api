package uk.ac.westminster.products_api.model;

public abstract class Product {
    private Long id;
    private String name;
    private double price;

    public Product(){}

    public Product(Long id, String name, double price){
        this.id = id;
        this.name = name;
        setPrice(price); //use the setter so the "no negative price" rule also applies here
    }

    public Long getId(){

        return id;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){

        return price;
    }

    public void setId(Long id){
        this.id=id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPrice(double price){
        if(price < 0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

//    public String getSummary(){
//        return "Product: Name: "+ name + " | Price: "+ price;
//    }

    public abstract String getSummary();
}
