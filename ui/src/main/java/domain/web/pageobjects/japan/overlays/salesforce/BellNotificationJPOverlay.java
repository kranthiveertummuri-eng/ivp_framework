package domain.web.pageobjects.japan.overlays.salesforce;

import domain.web.pageobjects.overlays.salesforce.BellNotificationOverlay;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.visible;
import static org.testng.Assert.assertTrue;

public class BellNotificationJPOverlay extends BellNotificationOverlay {

    @Override
    public LocalDateTime getTimestampFromBellNotification(String notificationMessage) {
        String notificationText = notificationList.find(matchText(notificationMessage + ".*")).shouldBe(visible).getText();
        Pattern dateTimePattern = Pattern.compile("(\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}).*");
        Matcher m = dateTimePattern.matcher(notificationText);
        if (m.find()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd H:mm", Locale.JAPAN);
            return LocalDateTime.parse(m.group(1), formatter);
        } else {
            throw new AssertionError("'" + notificationText + "' is not a valid notification");
        }
    }

    @Override
    public IBellNotificationOverlay verifyTimeStampOnBellNotification(String notificationMessage, LocalDateTime from, LocalDateTime to) {
        LocalDateTime notificationTime = getTimestampFromBellNotification(notificationMessage);
        assertTrue(notificationTime.isAfter(from) && notificationTime.isBefore(to));
        return this;
    }

}
