package pl.ffWorkApp.time;

import java.time.LocalDateTime;

public record TimeRange(LocalDateTime start, LocalDateTime end) {
    public TimeRange {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Time range cannot be null!");
        }
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start must be before end!");
        }
    }

    public boolean overlaps(TimeRange other) {
        if (other == null) {
            throw new IllegalArgumentException("Time range cannot be null!");
        }
        return this.start.isBefore(other.end) && this.end.isAfter(other.start);
    }
}