package pl.ffWorkApp.pricing;

import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.money.Money;
import pl.ffWorkApp.time.TimeUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardPricing implements PricingPolicy {

    @Override
    public Money price(Booking booking) {
        BigDecimal hours = BigDecimal.valueOf(TimeUtils.durationMinutes(booking.getStart(), booking.getEnd()))
                .divide(BigDecimal.valueOf(60));
        return booking.getResource().hourlyRate().multiply(hours);
    }
}