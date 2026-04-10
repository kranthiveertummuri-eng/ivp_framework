package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature implements Feature {

    private final String caseNumber;

    public LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getDuplicateSearchOverlay()
                .launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerification(caseNumber);
    }
}