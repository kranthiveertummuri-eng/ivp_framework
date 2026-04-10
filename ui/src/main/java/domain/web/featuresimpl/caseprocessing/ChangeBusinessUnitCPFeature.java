package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.RandomStringUtils;

public class ChangeBusinessUnitCPFeature implements Feature {

    private final String targetBU;

    public ChangeBusinessUnitCPFeature(String targetBU) {
        this.targetBU = targetBU;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .changeBUCP()
                .clickOnChangeBusinessUnitButton()
                .verifyApplyButtonEnabled(false)
                .selectTargetBU(targetBU)
                .setJustificationMessage(RandomStringUtils.randomAlphabetic(50))
                .clickApply()
                .verifyApplyButtonAlertMsg(UIStrings.APPLY_BTN_ALERT)
                .clickContinue();
    }
}
