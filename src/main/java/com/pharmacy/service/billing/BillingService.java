package com.pharmacy.service.billing;

import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.exception.ValidationException;
import com.pharmacy.model.billing.Invoice;
import com.pharmacy.repository.billing.InvoiceRepository;

import java.sql.Connection;
import java.util.*;

public class BillingService {

    private InvoiceRepository repo;

    public BillingService(Connection conn) {
        repo = new InvoiceRepository(conn);
    }

    // Generate Invoice
    public void generateInvoice(int prescriptionId, double amount) throws ValidationException {

        if (amount <= 0) {
            throw new ValidationException("Amount must be greater than 0");
        }

        Invoice invoice = new Invoice(
                prescriptionId,
                new Date(),
                amount,
                "PENDING"
        );

        repo.save(invoice);
    }

    // Pay Invoice
    public void processPayment(int prescriptionId) throws ResourceNotFoundException {
        repo.markAsPaid(prescriptionId);
    }


    // Get All
    public List<Invoice> getBillingHistory() {
        return repo.findAll();
    }
}