package domain.web.featuresimpl.globalheader;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyNoticePopupDisplayedFeature implements Feature {

    public VerifyNoticePopupDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedNoticeOverlay()
                .verifyNoticePopupDisplayed();
    }
}