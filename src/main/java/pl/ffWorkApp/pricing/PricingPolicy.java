package pl.ffWorkApp.pricing;

import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.money.Money;

public interface PricingPolicy {
    Money price(Booking booking);
}