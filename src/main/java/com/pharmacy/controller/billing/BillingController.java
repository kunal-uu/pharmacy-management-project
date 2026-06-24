package com.pharmacy.controller.billing;

import com.pharmacy.exception.ValidationException;
import com.pharmacy.model.billing.Invoice;
import com.pharmacy.service.billing.BillingService;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;
import com.pharmacy.exception.GlobalExceptionHandler;
public class BillingController {
	
    private BillingService service;
    private Scanner sc = new Scanner(System.in);
    private void generateInvoice() {

        try {
            System.out.print("Prescription ID: ");
            int pid = sc.nextInt();

            System.out.print("Amount: ");
            double amt = sc.nextDouble();

            service.generateInvoice(pid, amt);

            System.out.println("----Invoice created-----");

        } catch (Exception e) {
            com.pharmacy.exception.GlobalExceptionHandler.handleException(e);
        }
    }
    
    private void processPayment() {

        try {
            System.out.print("Enter Prescription ID: ");
            int pid = sc.nextInt();

            service.processPayment(pid);

            System.out.println("----Payment updated-----");

        } catch (Exception e) {
        	GlobalExceptionHandler geh=new GlobalExceptionHandler();
            geh.handleException(e);
        }
    }

    public BillingController(Connection conn) {
     service = new BillingService(conn);
    }

    public void start() throws ValidationException{

        while (true) {
            System.out.println("\n==== BILLING MENU ====");
            System.out.println("1. Generate Invoice");
            System.out.println("2. Process Payment");
            System.out.println("3. View History");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
            case 1:
                generateInvoice();
                break;

            case 2:
                processPayment();
                break;

            case 3:
                List<Invoice> list = service.getBillingHistory();

                for (Invoice i : list) {
                    System.out.println(
                        "InvoiceID: " + i.getInvoiceId() +
                        " | PrescriptionID: " + i.getPrescriptionId() +
                        " | Amount: " + i.getTotalAmount() +
                        " | Status: " + i.getPaymentStatus()
                    );
                }
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid option");
        }
        }
    }
}