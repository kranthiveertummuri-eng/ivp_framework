package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature implements Feature {

    private final String caseNumber;
    private boolean shouldWaitForCCScreen = true;

    public LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }
    public LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(String caseNumber, boolean shouldWaitForCCScreen) {
        this.caseNumber = caseNumber;
        this.shouldWaitForCCScreen = shouldWaitForCCScreen;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getDuplicateSearchOverlay()
                .launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButton(caseNumber, shouldWaitForCCScreen);
    }
}
