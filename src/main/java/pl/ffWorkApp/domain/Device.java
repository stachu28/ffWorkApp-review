package pl.ffWorkApp.domain;

import pl.ffWorkApp.money.Money;

public class Device extends Resource {
    private static final Money BASE_DEVICE_RATE = Money.of("40");
    private final int quantity;

    public Device(String name, int quantity) {
        super(name);
        this.quantity = quantity;
    }

    public Device(String name, int quantity, Money customHourlyRate) {
        super(name, customHourlyRate);
        this.quantity = quantity;
    }

    @Override
    protected Money baseRatePerHour() {
        return BASE_DEVICE_RATE;
    }

    @Override
    public String describe() {
        return "Device: " + getName() + ", quantity: " + quantity;
    }

    public int getQuantity() {
        return quantity;
    }
}