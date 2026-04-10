package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyForAlertDialogPopupPresence implements Feature {
    private final String alertMessage;

    public VerifyForAlertDialogPopupPresence(String alertMessage) {
        this.alertMessage = alertMessage;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getInformationOverlay().verifyInformationPopupMessage(alertMessage);
    }
}