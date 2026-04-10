package domain.web.featuresimpl.caseintake;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyNoticeFeature implements Feature {

    private final String message;

    public VerifyNoticeFeature(String message) {
        this.message = message;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .verifyNoticePopupMessage(message)
                .clickCloseOnNoticePopUp();
    }
}