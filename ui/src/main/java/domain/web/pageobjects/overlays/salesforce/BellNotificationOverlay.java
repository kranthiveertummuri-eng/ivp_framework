package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.TimeUtils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static org.testng.Assert.assertTrue;
import static utils.JavaScriptFunction.waitForHTML;

public class BellNotificationOverlay extends AbstractOverlay implements IBellNotificationOverlay {
    private final SelenideElement parent = $("div.unsNotificationsPanel");

    protected ElementsCollection notificationList = parent.$$("li.notification-row");

    @Override
    public IBellNotificationOverlay verifyPrintNotificationDisplayed(String message) {
        notificationList.shouldHave(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(10));
        boolean notificationDisplayed = notificationList.stream().anyMatch(el -> el.text().contains(message));
        assertTrue(notificationDisplayed, "Print notification is not displayed!");
        return this;
    }

    @Override
    public boolean verifyNotificationDisplayed(String message) {
        TimeUtils.tryWaitUntil(() -> !notificationList.isEmpty());
        if (notificationList.isEmpty()) {
            waitForHTML();
            CaseIntakePageFactory.getWrappedUserMenu().clickBellNotification();
            waitForHTML();
        }
        notificationList.shouldHave(CollectionCondition.sizeGreaterThan(0), TimeUtils.TIMEOUT_XXXL);
        return notificationList.stream().anyMatch(d -> d.getText().contains(message));
    }

    @Override
    public IBellNotificationOverlay verifyTimeStampOnBellNotification(String notificationMessage, LocalDateTime from, LocalDateTime to) {
        LocalDateTime notificationTime = getTimestampFromBellNotification(notificationMessage);
        assertTrue(notificationTime.isAfter(from) && notificationTime.isBefore(to));
        return this;
    }

    @Override
    public LocalDateTime getTimestampFromBellNotification(String notificationMessage) {
        String notificationText = notificationList.find(matchText(notificationMessage + ".*")).shouldBe(visible).getText();
        Pattern dateTimePattern = Pattern.compile("(\\d{2}-\\w{3}-\\d{4} \\d{2}:\\d{2} [AP]M).*");
        Matcher m = dateTimePattern.matcher(notificationText);
        if (m.find()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a", Locale.US);
            return LocalDateTime.parse(m.group(1), formatter);
        } else {
            throw new AssertionError("'" + notificationText + "' is not a valid notification");
        }
    }

    @Override
    public IFormPrintPreviewTab clickOnNotification(String reportId) {
        notificationList.find(text(reportId)).click();
        waitForHTML();
        return CaseIntakePageFactory.getFormPrintPreviewTab();
    }
}