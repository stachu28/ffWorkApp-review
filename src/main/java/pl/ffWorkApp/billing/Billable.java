package pl.ffWorkApp.billing;

import pl.ffWorkApp.domain.Booking;

public interface Billable {
    Invoice toInvoice(Booking booking);
}