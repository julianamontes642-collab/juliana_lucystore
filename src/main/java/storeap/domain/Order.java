package storeap.domain;

import java.awt.*;
import java.util.List;

public class Order {
    int idOrder;
    String date;
    Customer customer;
    List<Product> products;
    double total;
    String orderType;

    public Order(){}

    public Order(int idOrder, String date, Customer customer, List<Product> products, double total, String orderType) {
        this.idOrder = idOrder;
        this.date = date;
        this.customer = customer;
        this.products = products;
        this.total = total;
        this.orderType = orderType;
    }

    // own methods
    public Order createOrder(Order order){
        return null;
    }

    public Order updateOrder(Order order){
        return null;
    }

    public List<Order> getAllOrder(){
        return null;
    }

    public Order getOrderById(int id){
        return null;
    }

    public void deleteOrder(int id){}

    //getter and setter

    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
}