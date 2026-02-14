package com.example.invoice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

import com.example.invoice.model.*;
import com.example.invoice.repository.*;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;

    public Invoice getInvoice(Long id) {
        return invoiceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
    }

    public Invoice createInvoice(Invoice invoice) {

        double total = 0;

        for (InvoiceLine line : invoice.getLines()) {
            double lineTotal = line.getQuantity() * line.getUnitPrice();
            line.setLineTotal(lineTotal);
            line.setInvoice(invoice);
            total += lineTotal;
        }

        invoice.setTotal(total);
        invoice.setBalanceDue(total);
        invoice.setAmountPaid(0.0);

        return invoiceRepo.save(invoice);
    }

    public Invoice addPayment(Long id, Double amount) {

        Invoice invoice = getInvoice(id);

        if (amount <= 0)
            throw new RuntimeException("Amount must be greater than 0");

        if (amount > invoice.getBalanceDue())
            throw new RuntimeException("Overpayment not allowed");

        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());
        payment.setInvoice(invoice);

        invoice.getPayments().add(payment);

        double newPaid = invoice.getAmountPaid() + amount;
        invoice.setAmountPaid(newPaid);

        double newBalance = invoice.getTotal() - newPaid;
        invoice.setBalanceDue(newBalance);

        if (newBalance == 0)
            invoice.setStatus("PAID");

        return invoiceRepo.save(invoice);
    }

    public Invoice archive(Long id) {
        Invoice invoice = getInvoice(id);
        invoice.setIsArchived(true);
        return invoiceRepo.save(invoice);
    }

    public Invoice restore(Long id) {
        Invoice invoice = getInvoice(id);
        invoice.setIsArchived(false);
        return invoiceRepo.save(invoice);
    }
}