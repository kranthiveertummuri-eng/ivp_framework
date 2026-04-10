package domain.web.pageobjects.pages.salesforce;

import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.overlays.salesforce.IUserMenuOverlay;

import java.time.Duration;

public interface IUserMenu {

    IUserMenuOverlay openUserMenu();

    IBellNotificationOverlay clickBellNotification();

    int getBellNotificationCount();

    IUserMenu waitUntilBellNotificationAppears(Duration duration);

    IUserMenu verifyBellNotificationCounterIncreasedByOne(int count);
}
