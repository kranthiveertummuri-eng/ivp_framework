package domain.web.featuresimpl.caseintake.changeBU;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ChangeBUUsingAutoCalculateFeatureCancel implements Feature {

    private String alertMessage;

    public ChangeBUUsingAutoCalculateFeatureCancel(String alertMessage){
        this.alertMessage = alertMessage;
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
                .clickAutoCalculateTargetBU()
                .verifyAutoCalculateButtonAlertMsg(alertMessage)
                .clickCancel()
                .verifyApplyButtonEnabled(false)
                .verifyThatEnterJustificationTextAreaIsEnabled()
                .verifyJustificationMessage("");
    }
}
