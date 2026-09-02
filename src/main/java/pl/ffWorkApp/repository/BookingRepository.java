package pl.ffWorkApp.repository;

import pl.ffWorkApp.domain.Booking;
import pl.ffWorkApp.domain.Resource;
import pl.ffWorkApp.domain.User;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    void add(Booking booking);

    Optional<Booking> findById(String id);

    List<Booking> findAll();

    List<Booking> findByResource(Resource resource);

    List<Booking> findByUser(User user);
}