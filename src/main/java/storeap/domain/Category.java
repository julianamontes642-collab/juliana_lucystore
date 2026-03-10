package storeap.domain;

import java.util.List;

public class Category {
    int idCategory;
    String description;
    boolean status;

    //constructor
    public Category(){}

    public Category(int idCategory, String description, boolean status) {
        this.idCategory = idCategory;
        this.description = description;
        this.status = status;
    }

    //own methods
    public Category createCategory(Category category){
        return null;
    }

    public Category updateCategory(Category category){
        return null;
    }

    public List<Category> getAllCategory(){
        return null;
    }

    public Category getProductById(int id){
        return null;
    }

    public void deleteCategory(int id){}

    //getter and setter

    public int getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(int idCategory) {
        this.idCategory = idCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
