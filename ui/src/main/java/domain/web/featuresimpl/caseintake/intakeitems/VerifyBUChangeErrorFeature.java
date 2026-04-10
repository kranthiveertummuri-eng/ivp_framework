package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyBUChangeErrorFeature extends IntakeRecordBaseFeature implements Feature {

    private final String targetBU;


    public VerifyBUChangeErrorFeature(String targetBU) {
        this.targetBU = targetBU;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBU()
                .clickOnChangeBusinessUnitButton()
                .verifyApplyButtonEnabled(false)
                .selectTargetBU(targetBU)
                .clickApply();
        UnifiedPageFactory.getChangeBUOverlay()
                .verifyJustificationErrorMessage(UIStrings.JUSTIFICATION_TEXT_REQUIRED);
    }
}