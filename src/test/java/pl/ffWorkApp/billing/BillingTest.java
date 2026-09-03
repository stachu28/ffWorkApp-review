package pl.ffWorkApp.billing;

import pl.ffWorkApp.domain.CompanyUser;
import pl.ffWorkApp.money.Money;

import java.time.LocalDateTime;

public class BillingTest {
    private static final CompanyUser BUYER = new CompanyUser("user@company.com", "John Doe", "TestCompany Ltd.",
            "521621721");
    private static final Money AMOUNT = Money.of("100");
    private static final String DESCRIPTION = "Test invoice description";
    private static final LocalDateTime NOW = LocalDateTime.now();

    static void main(String[] args) {
        testInvoiceCreation();
        testInvoiceValidation();
        testInvoiceToString();
    }

    private static void testInvoiceToString() {
        System.out.println("\n* Invoice ToString Test *");
        Invoice invoice = new Invoice("0006", NOW, BUYER, AMOUNT, DESCRIPTION);
        System.out.println(invoice);
    }

    private static void testInvoiceValidation() {
        System.out.println("\n* Invoice Validation Test *");
        try {
            new Invoice("", NOW, BUYER, AMOUNT, DESCRIPTION);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Invoice(null, NOW, BUYER, AMOUNT, DESCRIPTION);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Invoice("0002", NOW, null, AMOUNT, DESCRIPTION);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Invoice("0003", NOW, BUYER, null, DESCRIPTION);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Invoice("0004", NOW, BUYER, AMOUNT, "");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Invoice("0003", NOW, BUYER, AMOUNT, null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testInvoiceCreation() {
        System.out.println("* Invoice Creation Test *");
        Invoice invoice = new Invoice("0002", NOW, BUYER, AMOUNT, DESCRIPTION);
        System.out.println("Invoice number: " + invoice.getInvoiceNumber());
        System.out.println("Issue date: " + invoice.getIssueDate());
        System.out.println("Buyer: " + invoice.getBuyer());
        System.out.println("Total: " + invoice.getTotal());
        System.out.println("Description: " + invoice.getInvoiceDescription());
    }
}