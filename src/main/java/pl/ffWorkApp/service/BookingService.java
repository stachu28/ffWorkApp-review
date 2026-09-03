package pl.ffWorkApp.service;

import pl.ffWorkApp.domain.*;
import pl.ffWorkApp.pricing.PricingPolicy;
import pl.ffWorkApp.repository.BookingRepository;
import pl.ffWorkApp.repository.ResourceRepository;
import pl.ffWorkApp.repository.UserRepository;
import pl.ffWorkApp.time.TimeRange;

import java.time.LocalDateTime;
import java.util.List;

public class BookingService {
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final BookingRepository bookingRepository;
    private PricingPolicy pricingPolicy;


    public BookingService(UserRepository userRepository, ResourceRepository resourceRepository,
                          BookingRepository bookingRepository, PricingPolicy pricingPolicy) {
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
        this.bookingRepository = bookingRepository;
        this.pricingPolicy = pricingPolicy;
    }

    public Booking book(String userEmail, String resourceName, LocalDateTime start, LocalDateTime end) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));
        Resource resource = resourceRepository.findByName(resourceName)
                .orElseThrow(() -> new IllegalArgumentException("Resource not found!"));
        return book(user, resource, start, end);
    }

    public Booking book(String userEmail, String resourceName, LocalDateTime start, int durationMinutes) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found!"));
        Resource resource = resourceRepository.findByName(resourceName)
                .orElseThrow(() -> new IllegalArgumentException("Resource not found!"));
        return book(user, resource, start, durationMinutes);
    }

    public Booking book(User user, Resource resource, LocalDateTime start, LocalDateTime end) {
        validateBookingInput(user, resource, start, end);
        validateResourceAvailability(resource, start, end);
        Booking booking = new Booking(user, resource, start, end);
        booking.setCalculatedPrice(pricingPolicy.price(booking));
        bookingRepository.add(booking);
        return booking;
    }

    private void validateResourceAvailability(Resource resource, LocalDateTime start, LocalDateTime end) {
        if (!isResourceAvailable(resource, start, end)) {
            throw new IllegalArgumentException("Resource is not available in selected timeframe");
        }
    }

    private static void validateBookingInput(User user, Resource resource, LocalDateTime start, LocalDateTime end) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (resource == null) {
            throw new IllegalArgumentException("Resource cannot be null");
        }
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start time and/or end time cannot be null");
        }
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("End time must be after start time");
        }
    }

    public Booking book(User user, Resource resource, LocalDateTime start, int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0 minutes.");
        }
        LocalDateTime end = start.plusMinutes(durationMinutes);
        return book(user, resource, start, end);
    }

    private boolean isResourceAvailable(Resource resource, LocalDateTime start, LocalDateTime end) {
        List<Booking> bookings = bookingRepository.findByResource(resource);
        TimeRange requestedBookingRange = new TimeRange(start, end);
        int overlappingBookings = 0;
        for (Booking booking : bookings) {
            if (booking.getStatus() != BookingStatus.PENDING && booking.getStatus() != BookingStatus.CONFIRMED) {
                continue;
            }
            TimeRange existingBookingRange = new TimeRange(booking.getStart(), booking.getEnd());
            if (requestedBookingRange.overlaps(existingBookingRange)) {
                overlappingBookings++;
            }
        }
        if (resource instanceof Device device) {
            return overlappingBookings < device.getQuantity();
        }
        return overlappingBookings == 0;
    }

    public void confirm(String bookingId) {
        findBooking(bookingId).confirm();
    }

    public void cancel(String bookingId) {
        findBooking(bookingId).cancel();
    }

    public void complete(String bookingId) {
        findBooking(bookingId).complete();
    }

    private Booking findBooking(String bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + bookingId));
    }

    public void setPricingPolicy(PricingPolicy pricingPolicy) {
        if (pricingPolicy == null) {
            throw new IllegalArgumentException("Pricing policy cannot be null!");
        }
        this.pricingPolicy = pricingPolicy;
    }
}