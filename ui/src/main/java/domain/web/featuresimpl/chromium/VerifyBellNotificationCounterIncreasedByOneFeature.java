package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyBellNotificationCounterIncreasedByOneFeature implements Feature {

    private final int count;

    public VerifyBellNotificationCounterIncreasedByOneFeature(int count) {
        this.count = count;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedUserMenu()
                .verifyBellNotificationCounterIncreasedByOne(count);
    }
}