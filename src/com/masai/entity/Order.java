package com.masai.entity;

import com.masai.enums.OrderStatus;

public class Order {
    int orderId;
    OrderStatus order;

    public Order(int orderId, OrderStatus order){
        this.orderId=orderId;
        this.order = order;
    }

    public void printStatus(){
        System.out.println("Order Id : "+orderId+" Order Status : "+order);
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public OrderStatus getOrder() {
        return order;
    }

    public void setOrder(OrderStatus order) {
        this.order = order;
    }
}
