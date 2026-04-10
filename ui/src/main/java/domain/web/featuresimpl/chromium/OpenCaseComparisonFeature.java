package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class OpenCaseComparisonFeature implements Feature {

    private boolean shouldWaitForCCScreen = true;

    public OpenCaseComparisonFeature() {
    }

    public OpenCaseComparisonFeature(boolean shouldWaitForCCScreen) {
        this.shouldWaitForCCScreen = shouldWaitForCCScreen;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCasePreocessingItemScreen()
                .openCaseComparison(shouldWaitForCCScreen);
    }
}
