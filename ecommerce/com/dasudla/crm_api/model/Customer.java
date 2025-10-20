package com.dasudla.crm_api.model;

import java.util.Set;
import com.dasudla.crm_api.model.enums.CustomerType;
import com.dasudla.crm_api.model.enums.TaxIdType;

public class Customer extends Person {
    private String customerCode;
    private String taxId;
    private TaxIdType taxIdType;
    private CustomerType customerType;
    private Set<SaleOrder> saleOrders;

    // Constructor por defecto
    public Customer() {}

    // Constructor con todos los atributos
    public Customer(String customerCode,
                    String taxId,
                    TaxIdType taxIdType,
                    CustomerType customerType,
                    Set<SaleOrder> saleOrders) {
        this.customerCode = customerCode;
        this.taxId = taxId;
        this.taxIdType = taxIdType;
        this.customerType = customerType;
        this.saleOrders = saleOrders;
    }

    // Getters y Setters
    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String customerCode) { this.customerCode = customerCode; }

    public String getTaxId() { return taxId; }
    public void setTaxId(String taxId) { this.taxId = taxId; }

    public TaxIdType getTaxIdType() { return taxIdType; }
    public void setTaxIdType(TaxIdType taxIdType) { this.taxIdType = taxIdType; }

    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }

    public Set<SaleOrder> getSaleOrders() { return saleOrders; }
    public void setSaleOrders(Set<SaleOrder> saleOrders) { this.saleOrders = saleOrders; }
