package domain.web.featuresimpl.caseintake.changeBU;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.RandomStringUtils;

public class ChangeBUUsingAutoCalculateFeature implements Feature {

    private String alertMessage;

    public ChangeBUUsingAutoCalculateFeature(String alertMessage){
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
                .clickContinue();
    }
}
