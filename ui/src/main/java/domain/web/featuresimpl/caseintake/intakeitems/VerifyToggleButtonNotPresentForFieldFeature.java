package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyToggleButtonNotPresentForFieldFeature implements Feature {

    private final String fieldLabel;

    public VerifyToggleButtonNotPresentForFieldFeature(String fieldLabel) {
        this.fieldLabel = fieldLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyToggleNotPresent(fieldLabel);
    }
}