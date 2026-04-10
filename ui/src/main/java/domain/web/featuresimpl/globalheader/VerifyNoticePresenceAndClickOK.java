package domain.web.featuresimpl.globalheader;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

public class VerifyNoticePresenceAndClickOK implements Feature {
    private final String alertMessage;

    public VerifyNoticePresenceAndClickOK(String noticeMessage) {
        this.alertMessage = noticeMessage;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getNoticeOverlay()
                .verifyNoticePopupMessage(alertMessage)
                .ok();
        JavaScriptFunction.waitForHTML();
    }
}