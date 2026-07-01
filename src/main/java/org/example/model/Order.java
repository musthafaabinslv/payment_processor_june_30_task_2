package org.example.model;

import org.example.config.AppConfig;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerName;
    private final List<OrderItem> items;
    private OrderStatus status;
    private Discount discount = new NoDiscount();

    public Order(Builder builder) {
        this.customerName = builder.customerName;
        this.items = builder.items;
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item){
        if (status == OrderStatus.PAID) {
            System.out.println("Can not add the item.Order is already paid.");
            return;
        }
        items.add(item);
    }

    public double calculateTotal(){
        double totalAmount = 0;
        for (OrderItem item : items) {
            totalAmount += item.calculateTotal();
        }
        totalAmount = discount.apply(totalAmount);
        double tax = totalAmount * AppConfig.getInstance().getTaxRate();
        return totalAmount + tax;
    }

    public void markAsPaid(){
        if (items.isEmpty()) {
            System.out.println("Order has no items to Paid.");
            return;
        }
        this.status = OrderStatus.PAID;
    }

    public void applyDiscount(Discount discount){
        this.discount = discount;
    }

    public boolean isPaid(){
        return this.status == OrderStatus.PAID;
    }

    public List<OrderItem> getItems() {
        return items;
    }
    public String getCustomerName() {
        return customerName;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public static Builder builder(){
        return new Builder();
    }
    public static class Builder{
        private String customerName;
        private List<OrderItem> items = new ArrayList<>();
        public Builder customerName(String customerName){
            this.customerName = customerName;
            return this;
        }
        public Builder addItem(OrderItem item){
            this.items.add(item);
            return this;
        }
        public Order build(){
            if (customerName == null || customerName.isBlank()) {
                System.out.println("Please enter Customer name to make order.");
            }
            return new Order(this);
        }
    }
}
