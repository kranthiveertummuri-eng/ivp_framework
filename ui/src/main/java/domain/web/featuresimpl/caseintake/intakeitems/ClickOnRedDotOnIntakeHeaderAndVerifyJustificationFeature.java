package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.HoldJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnRedDotOnIntakeHeaderAndVerifyJustificationFeature implements Feature {

    private final String holdJustification;

    public ClickOnRedDotOnIntakeHeaderAndVerifyJustificationFeature(String holdJustification) {
        this.holdJustification = holdJustification;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .clickOnInboxStatus()
                .verifyInvalidJustificationText(holdJustification)
                .clickOnOKButton();

    }
}