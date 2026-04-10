package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

public class VerifyCasePrintUnblindingCheckboxFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private boolean isUnblindingEnabled;
    private boolean isUnblindingSelected;
    private boolean isHidden;

    public VerifyCasePrintUnblindingCheckboxFeature(InboxComponentModel model, boolean isHidden, boolean isUnblindingEnabled, boolean isUnblindingSelected) {
        this.model = model;
        this.isHidden = isHidden;
        this.isUnblindingEnabled = isUnblindingEnabled;
        this.isUnblindingSelected = isUnblindingSelected;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        if (isHidden) {
            page.recordPageHeader()
                    .clickCasePrintMultifunctionalBtn()
                    .verifyPopupOpen(true)
                    .isUnblindingCheckboxDisplayed(false)
                    .cancel();
        } else {
            page.recordPageHeader()
                    .clickCasePrintMultifunctionalBtn()
                    .verifyPopupOpen(true)
                    .isUnblindedCheckboxEnabled(isUnblindingEnabled)
                    .isUnblindingCheckboxDisplayed(isUnblindingSelected)
                    .cancel();
        }

    }
}