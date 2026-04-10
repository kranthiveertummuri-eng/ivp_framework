package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyComplexCaseComparisonStartedAlertFeature implements Feature {

    private final String intakeNumber;
    private final String caseNumber;

    public VerifyComplexCaseComparisonStartedAlertFeature(String intakeNumber, String caseNumber) {
        this.intakeNumber = intakeNumber;
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyComplexCaseComparisonStartedAlert(intakeNumber, caseNumber);
    }
}