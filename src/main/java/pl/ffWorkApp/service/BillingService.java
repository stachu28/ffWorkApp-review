package pl.ffWorkApp.service;

import pl.ffWorkApp.billing.Billable;
import pl.ffWorkApp.billing.Invoice;
import pl.ffWorkApp.domain.Booking;

import java.time.LocalDateTime;

public class BillingService implements Billable {
    private int invoiceCounter;

    @Override
    public Invoice toInvoice(Booking booking) {
        validateBooking(booking);
        String invoiceNumber = String.format("INV-%tY%<tm%<td-%d", LocalDateTime.now(), invoiceCounter++);
        String description = "Booking " + booking.getResource().getName() + " " + booking.getStart() + " - "
                + booking.getEnd();

        return new Invoice(invoiceNumber, LocalDateTime.now(), booking.getUser(), booking.getCalculatedPrice(),
                description);
    }

    private static void validateBooking(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }
        if (booking.getPayment() == null) {
            throw new IllegalArgumentException("Booking has not been paid");
        }
    }
}