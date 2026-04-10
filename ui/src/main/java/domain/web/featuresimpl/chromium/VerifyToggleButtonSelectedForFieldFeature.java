package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyToggleButtonSelectedForFieldFeature implements Feature {

    private final String fieldLabel;

    public VerifyToggleButtonSelectedForFieldFeature(String fieldLabel) {
        this.fieldLabel = fieldLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyToggleSelected(fieldLabel);
    }
}