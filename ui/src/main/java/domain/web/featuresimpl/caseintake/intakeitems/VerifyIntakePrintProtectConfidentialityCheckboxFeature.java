package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyIntakePrintProtectConfidentialityCheckboxFeature extends IntakeRecordBaseFeature implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private boolean isPCEnabled;
    private boolean isPCSelected;


    public VerifyIntakePrintProtectConfidentialityCheckboxFeature(InboxComponentModel model, boolean isPCEnabled, boolean isPCSelected) {
        this.model = model;
        this.isPCEnabled = isPCEnabled;
        this.isPCSelected = isPCSelected;

    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .print()
                .verifyPopupOpen(true)
                .isPIICheckboxSelected(isPCSelected)
                .isPIICheckboxEnabled(isPCEnabled)
                .cancel();
    }
}