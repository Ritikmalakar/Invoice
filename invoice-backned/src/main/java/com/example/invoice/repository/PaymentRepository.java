package com.example.invoice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.invoice.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByInvoiceId(Long invoiceId);
}