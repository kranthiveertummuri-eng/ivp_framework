package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOKOnAlertDialogPopupAndVerifyIfItDisappeared implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getInformationOverlay().ok();
        UnifiedPageFactory.getInformationOverlay().verifyInformationPopupIsNotVisible();
    }
}