package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

public class VerifyCasePrintOverlayFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;


    public VerifyCasePrintOverlayFeature(InboxComponentModel model) {
        this.model = model;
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
                .verifySubHeaderDisplayed()
                .isUnblindedCheckboxEnabled(true)
                .isUnblindedCheckboxSelected(true)
                .isPIICheckboxSelected(true)
                .isPIICheckboxEnabled(true)
                .selectPIICheckbox()
                .selectUnblindedCheckbox()
                .isPIICheckboxSelected(false)
                .isUnblindedCheckboxSelected(false)
                .verifyPopupOpen(true)
                .cancel()
                .recordPageHeader()
                .clickCasePrintMultifunctionalBtn()
                .verifyPopupOpen(true)
                .isPIICheckboxSelected(true)
                .isUnblindedCheckboxSelected(true)
                .verifyPIITooltip()
                .verifyUnblindedTooltip()
                .cancel();
    }
}