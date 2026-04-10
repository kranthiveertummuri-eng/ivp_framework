package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

public class VerifyCasePrintProtectConfidentialityCheckboxFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private boolean isPCEnabled;
    private boolean isPCSelected;


    public VerifyCasePrintProtectConfidentialityCheckboxFeature(InboxComponentModel model, boolean isPCEnabled, boolean isPCSelected) {
        this.model = model;
        this.isPCEnabled = isPCEnabled;
        this.isPCSelected = isPCSelected;

    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .clickCasePrintMultifunctionalBtn()
                .verifyPopupOpen(true)
                .isPIICheckboxEnabled(isPCEnabled)
                .isPIICheckboxSelected(isPCSelected)
                .cancel();
    }
}