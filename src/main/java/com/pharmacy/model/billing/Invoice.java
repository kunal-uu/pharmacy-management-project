package com.pharmacy.model.billing;

import java.util.Date;

public class Invoice {

    private int invoiceId;
    private int prescriptionId;
    private Date invoiceDate;
    private double totalAmount;
    private String paymentStatus;

    public Invoice() {}

    public Invoice(int prescriptionId, Date invoiceDate, double totalAmount, String paymentStatus) {
        this.prescriptionId = prescriptionId;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }

    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }

    public int getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(int prescriptionId) { this.prescriptionId = prescriptionId; }

    public Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Date invoiceDate) { this.invoiceDate = invoiceDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
}
