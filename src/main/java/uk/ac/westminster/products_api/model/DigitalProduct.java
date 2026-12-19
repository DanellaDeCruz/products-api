package uk.ac.westminster.products_api.model;

public class DigitalProduct extends Product implements Discountable{

    private String downloadUrl;
    private double fileSizeMB;
    private double discountedPrice;

    public DigitalProduct(){

    }

    public DigitalProduct(Long id, String name, double price, String downloadUrl, double fileSizeMB ){
        super(id,name,price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary(){
        return "Digital: Name: "+ getName() + " | Price: "+ getPrice() + " | Download URL: "+ downloadUrl + " | File size: "+ fileSizeMB;
    }

    @Override
    public void applyDiscount(double rate){
        if(rate < 0 || rate > 0.20){
            throw new IllegalArgumentException("Discount rate must be between 0 and 0.20");
        }
        discountedPrice = getPrice()*(1-rate);
    }

    public double getDiscountedPrice(){
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice){
        this.discountedPrice = discountedPrice;
    }

}
