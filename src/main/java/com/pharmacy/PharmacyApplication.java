package com.pharmacy;

import com.pharmacy.config.DatabaseConfig;
import com.pharmacy.controller.billing.BillingController;
import com.pharmacy.exception.ValidationException;

import java.sql.Connection;

public class PharmacyApplication {

    public static void main(String[] args) throws ValidationException {

        Connection conn = DatabaseConfig.getConnection();

        BillingController controller = new BillingController(conn);
        controller.start();
    }
}