package com.dasudla.crm_api.model;

import java.util.Calendar;

import com.dasudla.crm_api.model.enums.PaymentMethod;

public class Payment {
    private Long id;
    private SaleOrder saleOrder;
    private Float amount;
    private Calendar payDate;
    private PaymentMethod paymentMethod;

    // Constructor por defecto
    public Payment() {}

    // Constructor con todos los atributos
    public Payment(Long id,
                   SaleOrder saleOrder,
                   Float amount,
                   Calendar payDate,
                   PaymentMethod paymentMethod) {
        this.id = id;
        this.saleOrder = saleOrder;
        this.amount = amount;
        this.payDate = payDate;
        this.paymentMethod = paymentMethod;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public SaleOrder getSaleOrder() { return saleOrder; }
    public void setSaleOrder(SaleOrder saleOrder) { this.saleOrder = saleOrder; }

    public Float getAmount() { return amount; }
    public void setAmount(Float amount) { this.amount = amount; }

    public Calendar getPayDate() { return payDate; }
    public void setPayDate(Calendar payDate) { this.payDate = payDate; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", amount=" + amount +
                ", paymentMethod=" + paymentMethod +
                '}';
    }
}
