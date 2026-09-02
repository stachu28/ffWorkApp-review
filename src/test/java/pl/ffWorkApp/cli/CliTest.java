package test.java.pl.ffWorkApp.cli;

import pl.ffWorkApp.cli.Cli;
import pl.ffWorkApp.cli.CliFormatter;
import pl.ffWorkApp.cli.CommandParser;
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

import java.util.Scanner;

public class CliTest {

    public static void main(String[] args) {

        UserRepository userRepository =
                new InMemoryUserRepository();

        ResourceRepository resourceRepository =
                new InMemoryResourceRepository();

        BookingRepository bookingRepository =
                new InMemoryBookingRepository();

        BookingService bookingService =
                new BookingService(
                        userRepository,
                        resourceRepository,
                        bookingRepository,
                        new StandardPricing()
                );

        PaymentService paymentService =
                new PaymentService(bookingRepository);

        BillingService billingService =
                new BillingService();

        CommandParser parser =
                new CommandParser(new Scanner(System.in));

        Cli cli = new Cli(
                parser,
                new CliFormatter(),
                userRepository,
                resourceRepository,
                bookingRepository,
                bookingService,
                paymentService,
                billingService
        );

        cli.start();
    }
}