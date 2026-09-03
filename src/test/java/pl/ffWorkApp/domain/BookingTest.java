package pl.ffWorkApp.domain;

import java.time.LocalDateTime;
import java.util.Set;

public class BookingTest {
    public static void main(String[] args) {
        testBookingCreation();
        testBookingDuration();
        testStatusTransitions();
        testPendingToCancelled();
        testConfirmedToCancelled();
        testInvalidStatusTransitions();
    }

    private static void testInvalidStatusTransitions() {
        System.out.println("\n* Invalid Status Transitions Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        Booking booking = new Booking(user, room, LocalDateTime.of(2025, 9, 15, 10, 0),
                LocalDateTime.of(2025, 9, 15, 12, 30));
        booking.confirm();
        try {
            booking.cancel();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        try {
            booking.confirm();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        Booking pendingBooking = new Booking(user, room, LocalDateTime.of(2025, 9, 18, 10, 0),
                LocalDateTime.of(2025, 9, 18, 11, 0));
        try {
            pendingBooking.complete();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testConfirmedToCancelled() {
        System.out.println("\n* 'Confirmed' to 'Cancelled' Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        Booking booking = new Booking(user, room,
                LocalDateTime.of(2025, 9, 17, 10, 0),
                LocalDateTime.of(2025, 9, 17, 11, 0));
        booking.confirm();
        System.out.println("After confirm: " + booking.getStatus());
        booking.cancel();
        System.out.println("After cancel: " + booking.getStatus());
    }

    private static void testPendingToCancelled() {
        System.out.println("\n* 'Pending' to 'Canceled' Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        Booking booking = new Booking(user, room,
                LocalDateTime.of(2025, 9, 16, 10, 0),
                LocalDateTime.of(2025, 9, 16, 11, 0));
        System.out.println("Initial status: " + booking.getStatus());
        booking.cancel();
        System.out.println("After cancel: " + booking.getStatus());
    }

    private static void testStatusTransitions() {
        System.out.println("\n* Status Transitions Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        Booking booking = new Booking(user, room,
                LocalDateTime.of(2025, 9, 15, 10, 0),
                LocalDateTime.of(2025, 9, 15, 12, 30));
        System.out.println("Initial status: " + booking.getStatus());
        booking.confirm();
        System.out.println("After confirm: " + booking.getStatus());
        booking.complete();
        System.out.println("After complete: " + booking.getStatus());
    }

    private static void testBookingDuration() {
        System.out.println("\n* Duration Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        Booking booking = new Booking(user, room,
                LocalDateTime.of(2025, 9, 15, 10, 0),
                LocalDateTime.of(2025, 9, 15, 12, 30));
        System.out.println("Expected: 150 minutes");
        System.out.println("Actual: " + booking.durationMinutes() + " minutes");
    }

    private static void testBookingCreation() {
        System.out.println("\n* Booking Creation Test *");
        User user = new IndividualUser("test@example.com", "Test User");
        Room room = new Room("Test Room", 10, Set.of("projector"));
        LocalDateTime start = LocalDateTime.of(2025, 9, 15, 10, 0);
        LocalDateTime end = LocalDateTime.of(2025, 9, 15, 12, 30);
        Booking booking = new Booking(user, room, start, end);
        System.out.println("ID: " + booking.getId());
        System.out.println("User: " + booking.getUser());
        System.out.println("Resource: " + booking.getResource().getName());
        System.out.println("Start: " + booking.getStart());
        System.out.println("End: " + booking.getEnd());
        System.out.println("Status: " + booking.getStatus());
    }
}