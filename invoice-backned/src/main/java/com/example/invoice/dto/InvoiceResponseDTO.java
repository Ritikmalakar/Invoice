package com.example.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import com.example.invoice.model.*;

@Data
@AllArgsConstructor
public class InvoiceResponseDTO {

    private Invoice invoice;
    private List<InvoiceLine> lines;
    private List<Payment> payments;
}