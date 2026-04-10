package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyIntakeBulkOwnerChangeNoErrorFeature extends IntakeRecordBaseFeature implements Feature {

    public VerifyIntakeBulkOwnerChangeNoErrorFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedInboxItems().verifyShowErrorButtonIsVisible(false);
        UnifiedPageFactory.getQuickActionsErrorOverlay().verifyDialogIsNotShown();
    }
}
