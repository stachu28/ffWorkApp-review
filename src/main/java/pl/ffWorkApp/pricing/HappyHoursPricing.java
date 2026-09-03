package pl.ffWorkApp.pricing;

import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.money.Money;
import pl.ffWorkApp.time.TimeUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalTime;

public class HappyHoursPricing implements PricingPolicy {
    private static final BigDecimal HAPPY_HOURS_DISCOUNT = BigDecimal.valueOf(30);
    private static final int MINUTES_IN_HOUR = 60;

    @Override
    public Money price(Booking booking) {
        BigDecimal hours = BigDecimal.valueOf(TimeUtils.durationMinutes(booking.getStart(), booking.getEnd()))
                .divide(BigDecimal.valueOf(MINUTES_IN_HOUR), 2, RoundingMode.HALF_UP);
        Money price = booking.getResource().hourlyRate().multiply(hours);
        if (isHappyHours(booking)) {
            return price.applyDiscount(HAPPY_HOURS_DISCOUNT);
        }
        return price;
    }

    private boolean isHappyHours(Booking booking) {
        return !booking.getStart().toLocalTime().isBefore(LocalTime.of(14, 0))
                && !booking.getEnd().toLocalTime().isAfter(LocalTime.of(16, 0));
    }
}