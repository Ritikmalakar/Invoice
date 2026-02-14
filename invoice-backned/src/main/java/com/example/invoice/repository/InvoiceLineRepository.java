package com.example.invoice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.invoice.model.InvoiceLine;

public interface InvoiceLineRepository extends JpaRepository<InvoiceLine, Long> {
    List<InvoiceLine> findByInvoiceId(Long invoiceId);
}