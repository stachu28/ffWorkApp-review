package pl.ffWorkApp.service;

import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.payment.CardPayment;
import pl.ffWorkApp.payment.Payment;
import pl.ffWorkApp.repository.BookingRepository;

public class PaymentService {
    private final BookingRepository bookingRepository;

    public PaymentService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Payment pay(String bookingId, String last4) {
        Booking booking = findBooking(bookingId);
        validatePayment(booking);
        CardPayment cardPayment = new CardPayment(booking.getCalculatedPrice(), bookingId, last4);
        cardPayment.capture();
        booking.setPayment(cardPayment);
        return cardPayment;
    }

    private static void validatePayment(Booking booking) {
        if (booking.getCalculatedPrice() == null) {
            throw new IllegalArgumentException("Booking " + booking.getId() + " price has not been calculated");
        }
        if (booking.getPayment() != null) {
            throw new IllegalArgumentException("The booking " + booking.getId() + " has already been paid");
        }
    }

    private Booking findBooking(String bookingId) {
        return bookingRepository.findById(bookingId).orElseThrow(() ->
                new IllegalArgumentException("Booking " + bookingId + " not found"));
    }
}