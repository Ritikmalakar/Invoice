package com.example.invoice.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class InvoiceLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Integer quantity;
    private Double unitPrice;
    private Double lineTotal;

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;
}