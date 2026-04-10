package domain.web.pageobjects.overlays.salesforce;

import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;

import java.time.LocalDateTime;

public interface IBellNotificationOverlay {

    IBellNotificationOverlay verifyPrintNotificationDisplayed(String message);

    IFormPrintPreviewTab clickOnNotification(String message);

    boolean verifyNotificationDisplayed(String message);

    IBellNotificationOverlay verifyTimeStampOnBellNotification(String notificationMessage, LocalDateTime from, LocalDateTime to);

    LocalDateTime getTimestampFromBellNotification(String notificationMessage);
}
