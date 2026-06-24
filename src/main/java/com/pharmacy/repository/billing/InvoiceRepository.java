package com.pharmacy.repository.billing;

import com.pharmacy.exception.ResourceNotFoundException;
import com.pharmacy.exception.ValidationException;
import com.pharmacy.model.billing.Invoice;

import java.sql.*;
import java.util.*;

public class InvoiceRepository {

    private Connection conn;

    public InvoiceRepository(Connection conn) {
        this.conn = conn;
    }

    // INSERT
    public void save(Invoice invoice) throws ValidationException {
        try {
            String sql = "INSERT INTO Invoice (prescriptionId, invoiceDate, totalAmount, paymentStatus) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, invoice.getPrescriptionId());
            ps.setDate(2, new java.sql.Date(invoice.getInvoiceDate().getTime()));
            ps.setDouble(3, invoice.getTotalAmount());
            ps.setString(4, invoice.getPaymentStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            if (e.getMessage().contains("Duplicate")) {
                throw new ValidationException("Prescription ID already exists!");
            } else {
                throw new ValidationException("Error saving invoice");
            }
        }
    }
    

    // GET ALL
    public List<Invoice> findAll() {
        List<Invoice> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM Invoice";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Invoice inv = new Invoice();

                inv.setInvoiceId(rs.getInt("invoiceId"));
                inv.setPrescriptionId(rs.getInt("prescriptionId"));
                inv.setInvoiceDate(rs.getDate("invoiceDate"));
                inv.setTotalAmount(rs.getDouble("totalAmount"));
                inv.setPaymentStatus(rs.getString("paymentStatus"));

                list.add(inv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE PAYMENT
    public void markAsPaid(int prescriptionId) throws ResourceNotFoundException {
        try {
            String sql = "UPDATE Invoice SET paymentStatus='PAID' WHERE prescriptionId=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, prescriptionId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new ResourceNotFoundException("Prescription ID not found!");
            }

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error updating payment");
        }
    }

}