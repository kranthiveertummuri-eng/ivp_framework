package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnFollowUpReceivedNotificationFeature implements Feature {
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCasePreocessingItemScreen()
                .clickOnFollowUpReceivedNotification();
    }
}
