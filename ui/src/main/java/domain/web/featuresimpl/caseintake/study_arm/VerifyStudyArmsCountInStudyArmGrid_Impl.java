package domain.web.featuresimpl.caseintake.study_arm;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyStudyArmsCountInStudyArmGrid_Impl implements Feature {

    private final int expectedCount;

    public VerifyStudyArmsCountInStudyArmGrid_Impl(final int expectedCount) {
        this.expectedCount = expectedCount;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyStudyArmsCount(expectedCount);
    }
}
