package pl.ffWorkApp.payment;

import pl.ffWorkApp.money.Money;

public class PaymentTest {
    static void main(String[] args) {
        testCardPaymentCreation();
        testInitialStatus();
        testCapturePayment();
        testInvalidCardNumber();
        testPaymentToString();
    }

    private static void testPaymentToString() {
        System.out.println("\n* Payment ToString Test *");
        Money amount = Money.of("100");
        CardPayment payment = new CardPayment(amount, "Tst-001", "4321");
        System.out.println(payment);
    }

    private static void testInvalidCardNumber() {
        System.out.println("\n* Invalid Card Number Test *");
        Money amount = Money.of("100");
        try {
            new CardPayment(amount, "Tst-002", "123");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testCapturePayment() {
        System.out.println("\n* Capture Payment Test *");
        Money amount = Money.of("100");
        CardPayment payment = new CardPayment(amount, "Tst-001", "4321");
        System.out.println("Status before capture: " + payment.getStatus());
        payment.capture();
        System.out.println("Status after capture: " + payment.getStatus());
    }

    private static void testInitialStatus() {
        System.out.println("\n* Initial Status Test *");
        Money amount = Money.of("100");
        CardPayment payment = new CardPayment(amount, "Tst-001", "4321");
        if (payment.getStatus() == PaymentStatus.INITIATED) {
        } else {
            System.out.println("Expected: " + PaymentStatus.INITIATED + ", got: " + payment.getStatus());
        }
    }

    private static void testCardPaymentCreation() {
        System.out.println("\n* Card Payment Creation Test *");
        Money amount = Money.of("100");
        CardPayment payment = new CardPayment(amount, "Tst-001", "4321");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Amount: " + payment.getAmount());
        System.out.println("Card last 4 digits: " + payment.getCardLastFourDigits());
        System.out.println("Payment status: " + payment.getStatus());
    }
}