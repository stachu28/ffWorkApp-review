package pl.ffWorkApp.time;

import java.time.LocalDateTime;

public class TimeUtilsTest {
    static void main(String[] args) {
        testParse();
        testFormatting();
        testTimeCounting();
        testTimeRangeObject();
        testTimeRangeValidation();
        testTimeRangeOverlap();
    }

    private static void testTimeRangeOverlap() {
        System.out.println("\n* Time Range Overlap Test *");
        LocalDateTime start1 = TimeUtils.parse("2026-08-10 10:15");
        LocalDateTime end1 = TimeUtils.parse("2026-08-10 12:15");
        LocalDateTime start2 = TimeUtils.parse("2026-08-10 11:45");
        LocalDateTime end2 = TimeUtils.parse("2026-08-10 13:45");
        TimeRange timeRange1 = new TimeRange(start1, end1);
        TimeRange timeRange2 = new TimeRange(start2, end2);
        System.out.println("1st range: " + timeRange1.start() + " - " + timeRange1.end());
        System.out.println("2nd range: " + timeRange2.start() + " - " + timeRange2.end());
        System.out.println("Overlap: " + timeRange1.overlaps(timeRange2));
    }

    private static void testTimeRangeValidation() {
        System.out.println("\n* Time Range Validation Test *");
        LocalDateTime start = TimeUtils.parse("2026-08-10 12:26");
        LocalDateTime beforeStart = TimeUtils.parse("2026-08-10 10:31");
        System.out.println("Start: " + start + ", End (before start): " + beforeStart);
        try {
            new TimeRange(start, beforeStart);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testTimeRangeObject() {
        System.out.println("\n* TimeRange Object Test *");
        LocalDateTime start = TimeUtils.parse("2026-08-10 12:26");
        LocalDateTime end = TimeUtils.parse("2026-08-10 17:31");
        TimeRange timeRange = new TimeRange(start, end);
        System.out.println("Range start: " + timeRange.start());
        System.out.println("Range end: " + timeRange.end());
    }

    private static void testTimeCounting() {
        System.out.println("\n* Time Counting Test *");
        LocalDateTime start = TimeUtils.parse("2026-08-10 12:26");
        LocalDateTime end = TimeUtils.parse("2026-08-10 17:31");
        System.out.println("Start: " + start + ", End: " + end);
        System.out.println("Duration: " + TimeUtils.timeBetween(start, end));
        System.out.println("Duration in minutes: " + TimeUtils.durationMinutes(start, end) + " min");
    }

    private static void testFormatting() {
        System.out.println("\n* Formatting Test *");
        try {
            TimeUtils.parse("9.10.2026");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testParse() {
        System.out.println("\n* Parse Test *");
        LocalDateTime start = TimeUtils.parse("2026-08-10 12:26");
        LocalDateTime end = TimeUtils.parse("2026-08-10 17:31");
        System.out.println("Parsed start: " + start);
        System.out.println("Parsed end: " + end);
    }
}