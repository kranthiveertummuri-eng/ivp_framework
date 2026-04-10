package utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Calendar;
import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class DateUtil {

//    private final static ZoneId CI_USER_TIMEZONE = ZoneId.of("America/Panama");
    private final static ZoneId CI_USER_TIMEZONE = ZoneId.of("Asia/Kolkata");
    private final static ZoneId ORG_TIMEZONE = ZoneId.of("UTC");
    private final static DateTimeFormatter ADD_EDIT_DETAILS_DATE_TIME_FORMATTER = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-uuuu hh:mm a").toFormatter(Locale.US);
    private final static DateTimeFormatter ADD_EDIT_DETAILS_DATE_FORMATTER = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-uuuu").toFormatter(Locale.US);
    private final static DateTimeFormatter INBOX_ITEMS_LIST_FORMATTER = DateTimeFormatter.ofPattern("M/d/uuuu, h:mm a", Locale.US);
    private final static DateTimeFormatter BACKEND_DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    private final static DateTimeFormatter YYYYMMDD = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final static DateTimeFormatter DATE_TIME_INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddhhmm");
    private final static DateTimeFormatter DATE_COMMA_FORMAT = DateTimeFormatter.ofPattern("MMM dd, yyyy");

    private final static DateTimeFormatter DATE_TIME_NUMERIC_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm");

    private final static DateTimeFormatter GRID_DATE_TIME_FORMATTER = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-yyyy hh:mm a").toFormatter();
    public static String currentTime;

    public static String getCurrentDateFormat() {
        return LocalDate.now().format(YYYYMMDD).toUpperCase();
    }

    public static LocalDate getYesterdaysDateInYYYYmmDDFormat() {
        return LocalDate.now().minusDays(1);
    }

    public static String currentDateExtentReport() {
        //getting current date and time using Date class
        // DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
        Date dateobj = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss");
        currentTime = formatter.format(dateobj);
        //System.out.println(dateobj);
        return dateobj.toString().format(String.valueOf(dateobj)).replaceAll("[^A-Za-z0-9]", "_");

    }

    public static String getFormattedDateFromXML(String date) {
        if (Objects.isNull(date)) {
            return null;
        }
        if (StringUtils.isAlpha(date)) {
            return date;
        }
        int length = date.length();
        switch (length) {
            case 8:
                return LocalDate.of(Integer.parseInt(date.substring(0, 4)), Integer.parseInt(date.substring(4, 6)), Integer.parseInt(date.substring(6, 8)))
                        .format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
            case 6:
                return LocalDate.of(Integer.parseInt(date.substring(0, 4)), Integer.parseInt(date.substring(4, 6)), 1)
                        .format(DateTimeFormatter.ofPattern("MMM-yyyy"));
            case 4:
                return LocalDate.of(Integer.parseInt(date.substring(0, 4)), 1, 1)
                        .format(DateTimeFormatter.ofPattern("yyyy"));
            default:
                return date;
        }
    }

    public String dueDateFormulaCalculatorUtil(Date d, int dayDifference, Double formula, String dateFormat)
    {
        BigDecimal b1 = new BigDecimal(dayDifference);
        BigDecimal b2 = new BigDecimal(formula);
        BigDecimal b3 = b1.multiply(b2).setScale(1, RoundingMode.HALF_UP);
        int sec = (int) (b3.doubleValue() * 3600 * 24);
        int sign = 1;
        if (sec < 0) {
            sec = -sec;
            sign = -1;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        cal.add(Calendar.DATE, sign * (sec / 3600 / 24));
        cal.add(Calendar.HOUR_OF_DAY, sign * ((sec / 3600) % 24));
        cal.add(Calendar.MINUTE, sign * ((sec / 60) % 60));
        cal.add(Calendar.SECOND, sign * (sec % 60));
        return new SimpleDateFormat(dateFormat).format(cal.getTime());
    }

    public void DateFormatValidate(String format, String val) {
        DateFormat formatter = new SimpleDateFormat(format);
        formatter.setLenient(false);
        String value=val;
        if(format.contains("HH:mm aa")) {
            String p1 = value.split(" ")[1].split(":")[0];
            String p2 = value.split(" ")[1].split(":")[1];
            Integer i = Integer.parseInt(p1);
            if (value.contains("AM") && i == 12) {
                value = value.split(" ")[0] + " 00" + ":" + p2 + " " + value.split(" ")[2];
                //value=value.split(" ")[0]+ "00"+":"+p2+value.split(" ")[2];
            }
        }
        try {
            Date date = formatter.parse(value);
            System.out.println("validated DATE TIME : "+formatter.format(date));

            if (!value.equalsIgnoreCase(formatter.format(date))) {
                System.out.println("false");

            } else {
                System.out.println("true");
            }
        }catch( Exception s)
        {
            s.printStackTrace();
        }


    }

    public static String changeDateFormatOfStringDateValue(String dateValue, String exisitingFormat, String requiredFormat) throws ParseException {
        DateFormat formatter = new SimpleDateFormat(exisitingFormat);
        Date date = formatter.parse(dateValue);
        DateFormat formatter1 = new SimpleDateFormat(requiredFormat);
        String changedDate = formatter1.format(date).toUpperCase();
        return changedDate;
    }

    public static String getTodayDateInGivenFormatAndTimeZone(String requiredFormat,String timezone){
        DateFormat formatter = new SimpleDateFormat(requiredFormat);
        Date date = Calendar.getInstance(TimeZone.getTimeZone(timezone)).getTime();
        return formatter.format(date);
    }

    public static LocalDateTime convertDateFromInboxItemsListToLocalDateTime(String dateFromUi) {
        return LocalDateTime.parse(dateFromUi, INBOX_ITEMS_LIST_FORMATTER);
    }

    public static LocalDateTime convertDateFromInboxItemDetailsToLocalDateTime(String dateFromUi) {
        return LocalDateTime.parse(dateFromUi, ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
    }

    public static String convertInputDateToUserTimezoneFullDateTime(String inputDate, ZoneId userTimezone) {
        String dateToConvert = inputDate + " 12:00 AM";
        LocalDateTime localDateTime = LocalDateTime.parse(dateToConvert, ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
        return ZonedDateTime.of(localDateTime, ORG_TIMEZONE).withZoneSameInstant(userTimezone).toLocalDateTime().format(ADD_EDIT_DETAILS_DATE_TIME_FORMATTER).toUpperCase();
    }

    public static String convertInputDateToUserTimezoneDate(String inputDate, ZoneId userTimezone) {
        String dateToConvert = inputDate + " 12:00 AM";
        LocalDateTime localDateTime = LocalDateTime.parse(dateToConvert, ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
        return ZonedDateTime.of(localDateTime, ORG_TIMEZONE).withZoneSameInstant(userTimezone).toLocalDateTime().format(ADD_EDIT_DETAILS_DATE_FORMATTER).toUpperCase();
    }

    public static LocalDate convertInputDateToLocalDate(String inputDate) {
        return LocalDate.parse(inputDate, ADD_EDIT_DETAILS_DATE_FORMATTER);
    }

    public static String convertInputDateToBackendLRDDateTime(String inputDate) {
        String dateToConvert = inputDate + " 12:00 AM";
        LocalDateTime localDateTime = LocalDateTime.parse(dateToConvert, ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
        return ZonedDateTime.of(localDateTime, ORG_TIMEZONE).format(BACKEND_DATE_TIME_FORMATTER).toUpperCase();
    }

    public static String convertInputDateToBackendMRDDateTime(String inputDate, ZoneId zoneId) {
        String dateToConvert = inputDate + " 12:00 AM";
        LocalDateTime localDateTime = LocalDateTime.parse(dateToConvert, ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
        return ZonedDateTime.of(localDateTime, zoneId).withZoneSameInstant(ORG_TIMEZONE).format(BACKEND_DATE_TIME_FORMATTER).toUpperCase();
    }

    public static ZonedDateTime convertBackendDateTimeStringToZonedDateTime(String backendStringDateTime) {
        return ZonedDateTime.parse(backendStringDateTime);
    }

    public static String convertBackendDateTimeToUserTimezoneFullDateTime(String backendStringDateTime, ZoneId userTimezone) {
        return convertBackendDateTimeStringToZonedDateTime(backendStringDateTime).withZoneSameInstant(userTimezone).toLocalDateTime().format(ADD_EDIT_DETAILS_DATE_TIME_FORMATTER).toUpperCase();
    }

    public static String convertBackendDateTimeToUserTimezoneDate(String backendStringDateTime, ZoneId userTimezone) {
        return convertBackendDateTimeStringToZonedDateTime(backendStringDateTime).withZoneSameInstant(userTimezone).toLocalDateTime().format(ADD_EDIT_DETAILS_DATE_FORMATTER).toUpperCase();
    }

    public static String convertBackendDateToUIDate(String backendStringDateTime) {
        return LocalDate.parse(backendStringDateTime).format(ADD_EDIT_DETAILS_DATE_FORMATTER).toUpperCase();
    }

    public static Calendar localDateToCalendar(LocalDate localDate) {
        ZonedDateTime zonedDateTime = localDate.atStartOfDay(DateUtil.ORG_TIMEZONE);
        Instant instant = zonedDateTime.toInstant();
        Date date = Date.from(instant);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static Calendar randomCalendarDate() {
        long minDay = LocalDate.of(1990, 1, 1).toEpochDay();
        long maxDay = LocalDate.of(2022, 12, 31).toEpochDay();
        long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay);
        LocalDate randomDate = LocalDate.ofEpochDay(randomDay);

        return localDateToCalendar(randomDate);
    }

    public static Calendar localDateTimeToCalendar(LocalDateTime localDate) {
        ZonedDateTime zonedDateTime = localDate.atZone(DateUtil.ORG_TIMEZONE);
        Instant instant = zonedDateTime.toInstant();
        Date date = Date.from(instant);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static String convertLocalDateTimeToStringFullDateTime(LocalDateTime inputDate, boolean toUpperCase) {
        String date = inputDate.format(DateUtil.ADD_EDIT_DETAILS_DATE_TIME_FORMATTER);
        return toUpperCase?date.toUpperCase():date;
    }

    public static String convertLocalDateToStringFullDate(LocalDate inputDate) {
        return inputDate.format(DateUtil.ADD_EDIT_DETAILS_DATE_FORMATTER).toUpperCase();
    }

    public static String getCurrentFullDateTimeInSpecifiedTimeZone(ZoneId zoneId) {
        return ZonedDateTime.now(zoneId).toLocalDateTime().format(ADD_EDIT_DETAILS_DATE_TIME_FORMATTER).toUpperCase();
    }
    public static String getCurrentFullDateTimeInSpecifiedTimeZoneInMdYyyyFormat(ZoneId zoneId) {
        return ZonedDateTime.now(zoneId).toLocalDateTime().format(INBOX_ITEMS_LIST_FORMATTER).toUpperCase();
    }

    public static String convertToDateTimeInputFormat(LocalDateTime dateTime) {
        return dateTime.format(DateUtil.DATE_TIME_INPUT_FORMAT);
    }
    public static String convertToDateCommaFormat(LocalDate date) {
        return date.format(DateUtil.DATE_COMMA_FORMAT);
    }

    public static String convertToDateTimeNumericFormat(LocalDateTime dateTime) {
        return dateTime.format(DateUtil.DATE_TIME_NUMERIC_FORMAT);
    }

    public static String localDateTimeToBackendStringDateTime(LocalDateTime localDate) {
        return localDate.format(BACKEND_DATE_TIME_FORMATTER);
    }

    public static LocalDateTime convertZonedDateTimeToLocal(String input) {
        LocalDateTime time = LocalDateTime.parse(input, GRID_DATE_TIME_FORMATTER);
        return ZonedDateTime.of(time, CI_USER_TIMEZONE)
                .withZoneSameInstant(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}
