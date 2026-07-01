package org.example.payment;

import org.example.model.Order;
import org.example.model.PaymentResult;

import java.util.ArrayList;
import java.util.List;
public class PaymentProcessor {

    private List<Order> completedOrderList = new ArrayList<>();


    public PaymentResult process(Order order, PaymentMethod paymentMethod) {

        if (order.isPaid()) {
            return new PaymentResult(false, "Order is already paid.");
        }

        if (order.getItems().isEmpty()) {
            return new PaymentResult(false, "Order has no items.");
        }

        PaymentResult result = paymentMethod.pay(order.calculateTotal());

        if (result.isSuccessful()) {
            order.markAsPaid();
            completedOrderList.add(order);
        }

        return result;
    }

    public List<Order> getCompletedOrders() {
        return completedOrderList;
    }

}



