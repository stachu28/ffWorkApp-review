package test.java.pl.ffWorkApp.service;

import pl.ffWorkApp.billing.Invoice;
import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.domain.IndividualUser;
import pl.ffWorkApp.domain.Room;
import pl.ffWorkApp.domain.User;
import pl.ffWorkApp.money.Money;
import pl.ffWorkApp.payment.Payment;
import pl.ffWorkApp.pricing.StandardPricing;
import pl.ffWorkApp.repository.BookingRepository;
import pl.ffWorkApp.repository.ResourceRepository;
import pl.ffWorkApp.repository.UserRepository;
import pl.ffWorkApp.repository.inmemory.InMemoryBookingRepository;
import pl.ffWorkApp.repository.inmemory.InMemoryResourceRepository;
import pl.ffWorkApp.repository.inmemory.InMemoryUserRepository;
import pl.ffWorkApp.service.BillingService;
import pl.ffWorkApp.service.BookingService;
import pl.ffWorkApp.service.PaymentService;

import java.time.LocalDateTime;
import java.util.Set;

public class PaymentServiceTest {
    static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        ResourceRepository resourceRepository = new InMemoryResourceRepository();
        BookingRepository bookingRepository = new InMemoryBookingRepository();
        BookingService bookingService = new BookingService(userRepository, resourceRepository, bookingRepository,
                new StandardPricing());
        PaymentService paymentService = new PaymentService(bookingRepository);
        User user = new IndividualUser("test@user.com", "John Nowak");
        Room room = new Room("Test Room", Money.of("80"), 12, Set.of("projector", "whiteboard"));
        userRepository.add(user);
        resourceRepository.add(room);
        Booking testBooking = bookingService.book(user, room, LocalDateTime.of(2026, 8, 10, 10, 0),
                LocalDateTime.of(2026, 8, 10, 12, 0));
        System.out.println("\nTest booking: \n" + testBooking);

        System.out.println("\n* Payment Test *");
        Payment testPayment = paymentService.pay(testBooking.getId(), "1234");
        System.out.println(testPayment);

        System.out.println("\n* Booking Payment Test *");
        System.out.println(testBooking.getPayment());

        System.out.println("\n* Payment Status Test *");
        System.out.println("via payment: " + testPayment.getStatus());
        System.out.println("via booking: " + testBooking.getPayment().getStatus());

        System.out.println("\n* Invoice Test *");
        BillingService billingService = new BillingService();
        Invoice invoice = billingService.toInvoice(testBooking);
        System.out.println(invoice);
    }
}