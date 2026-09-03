package pl.ffWorkApp.domain;

import pl.ffWorkApp.money.Money;

import java.util.Set;

public class ResourceTest {
    static void main(String[] args) {
        testRoomCreation();
        testHotDesk();
        testFixedDesk();
        testDevice();
        testCustomHourlyRate();
    }

    private static void testCustomHourlyRate() {
        System.out.println("\n* Custom Hourly Rate Test *");
        Room room = new Room("Test Room 2", Money.of("100.00"), 20, Set.of("Projector", "Whiteboard"));
        System.out.println("Default room rate: " + Money.of("80.00"));
        System.out.println("Custom rate: " + room.getCustomHourlyRate());
        System.out.println("Actual hourly rate: " + room.hourlyRate());
    }

    private static void testDevice() {
        System.out.println("\n* Device Test *");
        Device device = new Device("Laptop", 5);
        System.out.println("Name: " + device.getName());
        System.out.println("Quantity: " + device.getQuantity());
        System.out.println("Description: " + device.describe());
        System.out.println("Hourly rate: " + device.hourlyRate());
    }

    private static void testFixedDesk() {
        System.out.println("\n* Fixed Desk Test *");
        Desk fixedDesk = new Desk("Desk 2", DeskType.FIXED);
        System.out.println("Name: " + fixedDesk.getName());
        System.out.println("Description: " + fixedDesk.describe());
        System.out.println("Hourly rate: " + fixedDesk.hourlyRate());
    }

    private static void testHotDesk() {
        System.out.println("\n* Hot Desk Test *");
        Desk hotDesk = new Desk("Desk 1", DeskType.HOT);
        System.out.println("Name: " + hotDesk.getName());
        System.out.println("Description: " + hotDesk.describe());
        System.out.println("Hourly rate: " + hotDesk.hourlyRate());
    }

    private static void testRoomCreation() {
        System.out.println("\n* Room Creation Test *");
        Room room = new Room("Test Room", 10, Set.of("projector", "printer", "computer"));
        System.out.println("Name: " + room.getName());
        System.out.println("Description: " + room.describe());
        System.out.println("Hourly rate: " + room.hourlyRate());
    }
}