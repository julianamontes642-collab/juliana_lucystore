package storeap.domain;

import java.util.List;

public class Product {
    int productId;
    String name;
    double price;
    int quantity;
    boolean state;
    Category category;

    //constructor
    public Product(){}

    public Product(int productId, String name, double price, int quantity, boolean state, Category category) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.state = state;
        this.category = category;
    }

    // own methods
    public Product createProduct(Product product){
        return null;
    }

    public Product updateProduct(Product product){
        return null;
    }

    public List<Product> getAllProduct(){
        return null;
    }

    public Product getProductById(int id){
        return null;
    }

    public void deleteProduct(int id){}

    //getter and setter

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
