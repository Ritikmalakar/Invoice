package com.example.invoice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.invoice.service.InvoiceService;
import com.example.invoice.model.Invoice;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
@CrossOrigin
public class InvoiceController {

    private final InvoiceService service;

    @GetMapping("/{id}")
    public Invoice getInvoice(@PathVariable Long id) {
        return service.getInvoice(id);
    }

    @PostMapping
    public Invoice createInvoice(@RequestBody Invoice invoice) {
        return service.createInvoice(invoice);
    }

    @PostMapping("/{id}/payments")
    public Invoice addPayment(@PathVariable Long id,
                              @RequestParam Double amount) {
        return service.addPayment(id, amount);
    }

    @PostMapping("/archive/{id}")
    public Invoice archive(@PathVariable Long id) {
        return service.archive(id);
    }

    @PostMapping("/restore/{id}")
    public Invoice restore(@PathVariable Long id) {
        return service.restore(id);
    }
}