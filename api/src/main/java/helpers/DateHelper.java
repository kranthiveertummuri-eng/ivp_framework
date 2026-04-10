package helpers;


import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;

public class DateHelper {
    public final static DateTimeFormatter dateFormatMDY = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.US).withZone(ZoneId.of("America/Los_Angeles"));
    public final static DateTimeFormatter dateFormatDMY = DateTimeFormatter.ofPattern("ddMMMyyyy", Locale.US).withZone(ZoneId.of("America/Los_Angeles"));
    public final static DateTimeFormatter dateFormDMYWithDash = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.US).withZone(ZoneId.of("America/Los_Angeles"));
    public final static DateTimeFormatter dateFormYYYYMMDD = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US).withZone(ZoneId.of("America/Los_Angeles"));
    public final static DateTimeFormatter dateTimeFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).withZone(ZoneId.of("America/Los_Angeles"));
    public final static DateTimeFormatter dateTimeFormat000 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS+0000");


    public static String getCurrentDate() {
        return dateFormatMDY.format(LocalDateTime.now());
    }

    public static String getPastDate() {
        return dateFormatMDY.format(LocalDateTime.now().minusDays(1));
    }

    public static String getPastTwoDays() {
        return dateFormatMDY.format(LocalDateTime.now().minusDays(2));
    }

    public static String getFutureDate() {
        return dateFormatMDY.format(LocalDateTime.now().plusDays(1));
    }

    public static String getCurrentDateFormatDMY() {
        return dateFormatDMY.format(LocalDateTime.now());
    }

    public static String getPastYearDateFormatDMY(long yearsToDeduct) {
        return dateFormatDMY.format(LocalDateTime.now().minusYears(yearsToDeduct));
    }

    public static String getPastDateFormatDMY() {
        return dateFormatDMY.format(LocalDateTime.now().minusDays(1));
    }
    public static String getPastDateFormatDDMMMYYYY() {
        return dateFormatDMY.format(LocalDateTime.now().minusDays(1));
    }

    public static String get2DaysPastDateFormatDMY() {
        return dateFormatDMY.format(LocalDateTime.now().minusDays(2));
    }

    public static String getCurrentDateTime() {
        return dateTimeFormat.format(LocalDateTime.now(ZoneOffset.UTC));
    }

    public static String getPastDateTime() {
        return dateTimeFormat.format(LocalDateTime.now().minusDays(1));
    }

    public static String convertDMYToDMYWithDash(String date){
        TemporalAccessor temporal = DateTimeFormatter
                .ofPattern("ddMMMyyyy")
                .parse(date);
        return DateTimeFormatter.ofPattern("dd-MMM-yyyy").format(temporal);
    }

}