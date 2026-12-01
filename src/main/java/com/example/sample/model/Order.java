package com.example.sample.model;

import info.shyamkumar.securedata.annotation.Masked;

public class Order {

    private String orderId;
    private String productName;
    private double amount;

    @Masked(type = "EMAIL")
    private String customerEmail;

    @Masked(type = "PHONE")
    private String shippingPhone;

    @Masked(type = "CARD")
    private String paymentCard;

    public Order() {
    }

    public Order(String orderId, String productName, double amount,
                 String customerEmail, String shippingPhone, String paymentCard) {
        this.orderId = orderId;
        this.productName = productName;
        this.amount = amount;
        this.customerEmail = customerEmail;
        this.shippingPhone = shippingPhone;
        this.paymentCard = paymentCard;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getShippingPhone() {
        return shippingPhone;
    }

    public void setShippingPhone(String shippingPhone) {
        this.shippingPhone = shippingPhone;
    }

    public String getPaymentCard() {
        return paymentCard;
    }

    public void setPaymentCard(String paymentCard) {
        this.paymentCard = paymentCard;
    }
}
