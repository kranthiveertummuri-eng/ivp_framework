package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyToggleButtonNotSelectedForFieldFeature implements Feature {

    private final String fieldLabel;

    public VerifyToggleButtonNotSelectedForFieldFeature(String fieldLabel) {
        this.fieldLabel = fieldLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyToggleNotSelected(fieldLabel);
    }
}