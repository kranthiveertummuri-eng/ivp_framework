package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyComplexCaseComparisonAlreadyExistsAlertFeature implements Feature {

    public VerifyComplexCaseComparisonAlreadyExistsAlertFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyComplexCaseComparisonAlreadyExistsAlert();
    }
}