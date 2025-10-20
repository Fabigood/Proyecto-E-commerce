package com.dasudla.crm_api;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

import com.dasudla.crm_api.model.Customer;
import com.dasudla.crm_api.model.OrderLine;
import com.dasudla.crm_api.model.Payment;
import com.dasudla.crm_api.model.Person;
import com.dasudla.crm_api.model.Product;
import com.dasudla.crm_api.model.SaleOrder;
import com.dasudla.crm_api.model.enums.CustomerType;
import com.dasudla.crm_api.model.enums.OrderStatus;
import com.dasudla.crm_api.model.enums.PaymentMethod;
import com.dasudla.crm_api.model.enums.TaxIdType;

public class ModelTest {
    public static void main(String[] args) {

        // Crear una persona
        Person p = new Person();
        p.setId(1L);
        p.setName("Fabio Gonzzalez");
        p.setEmail("fabiogon@example.com");
        p.setPhone("0992539413");
        p.setAddress("Quito, Ecuador");

        // Mostrar datos de la persona
        System.out.println("=== PERSONA ===");
        System.out.println(p);

        // Crear un cliente
        Customer c = new Customer();
        c.setCustomerCode("C001");
        c.setTaxId("1720000000");
        c.setTaxIdType(TaxIdType.CEDULA);
        c.setCustomerType(CustomerType.VIP);

        System.out.println("\n=== CLIENTE ===");
        System.out.println(c);

        // Crear un producto
        Product prod = new Product();
        prod.setId(100L);
        prod.setName("Cepillo dental eléctrico");
        prod.setPrice(29.99f);
        prod.setImage("cepillo.jpg");

        System.out.println("\n=== PRODUCTO ===");
        System.out.println(prod);

        // Crear una orden de venta
        SaleOrder order = new SaleOrder();
        order.setId(500L);
        order.setRefNumber("ORD-500");
        order.setTotal(59.98f);
        order.setRegistDate(Calendar.getInstance());
        order.setStatus(OrderStatus.PAYED);
        order.setCustomer(c);

        // Crear línea de orden
        OrderLine line = new OrderLine();
        line.setId(1L);
        line.setProduct(prod);
        line.setQuantity(2);
        line.setSaleOrder(order);

        Set<OrderLine> lines = new HashSet<>();
        lines.add(line);
        order.setOrderLines(lines);

        // Crear pago
        Payment pay = new Payment();
        pay.setId(900L);
        pay.setSaleOrder(order);
        pay.setAmount(59.98f);
        pay.setPayDate(Calendar.getInstance());
        pay.setPaymentMethod(PaymentMethod.CREDIT_CARD);

        Set<Payment> payments = new HashSet<>();
        payments.add(pay);
        order.setPayments(payments);

        System.out.println("\n=== ORDEN DE VENTA ===");
        System.out.println(order);
    }
}
