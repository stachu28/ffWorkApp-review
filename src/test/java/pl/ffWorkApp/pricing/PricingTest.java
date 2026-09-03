package pl.ffWorkApp.pricing;
import pl.ffWorkApp.domain.*;
import pl.ffWorkApp.money.Money;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

public class PricingTest {
    private static final Resource TEST_RESOURCE = new Room("Test Room", Money.of("100"), 10, Set.of());
    private static final User TEST_USER = new IndividualUser("test@email.com", "Test User");
    private static final LocalDateTime START = LocalDateTime.of(2026, 8, 16, 14, 0);
    private static final LocalDateTime END = LocalDateTime.of(2026, 8, 16, 16, 0);
    private static final Booking TEST_BOOKING = new Booking(TEST_USER, TEST_RESOURCE, START, END);
    private static final PricingPolicy STANDARD_PRICING = new StandardPricing();

    public static void main(String[] args) {
        standardPricingTest();
        happyHoursPricingTest();
        discountTest();
        customDiscountTest();
    }

    private static void standardPricingTest() {
        System.out.println("\n=== Standard Pricing Test ===");
        System.out.println("Hourly rate: " + TEST_RESOURCE.hourlyRate());
        System.out.println("Booking duration: " + TEST_BOOKING.durationMinutes() + " minutes");
        System.out.println("Standard price: " + STANDARD_PRICING.price(TEST_BOOKING));
    }

    private static void happyHoursPricingTest() {
        System.out.println("\n=== Happy Hours Pricing Test ===");
        HappyHoursPricing happyHoursPricing = new HappyHoursPricing();
        System.out.println("Hourly rate: " + TEST_RESOURCE.hourlyRate());
        System.out.println("Booking duration: " + TEST_BOOKING.durationMinutes() + " minutes");
        System.out.println("Happy hours price: " + happyHoursPricing.price(TEST_BOOKING));
    }

    private static void discountTest() {
        System.out.println("\n=== 30% Discount Test ===");
        Money normalPrice = STANDARD_PRICING.price(TEST_BOOKING);
        HappyHoursPricing happyHoursPricing = new HappyHoursPricing();
        Money discountedPrice = happyHoursPricing.price(TEST_BOOKING);
        System.out.println("Normal price: " + normalPrice);
        System.out.println("Discounted price (30% off): " + discountedPrice);
    }

    private static void customDiscountTest() {
        System.out.println("\n=== Custom Discount Test ===");
        BigDecimal discount = BigDecimal.valueOf(50);
        Money bookingPrice = STANDARD_PRICING.price(TEST_BOOKING);
        Money discountedPrice = bookingPrice.applyDiscount(discount);
        System.out.println("Original price: " + bookingPrice);
        System.out.println("Discount rate: " + discount + "%");
        System.out.println("Final price after discount: " + discountedPrice);
    }
}