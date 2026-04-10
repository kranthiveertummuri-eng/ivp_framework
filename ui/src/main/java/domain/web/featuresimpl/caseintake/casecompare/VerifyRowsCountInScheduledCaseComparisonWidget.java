package domain.web.featuresimpl.caseintake.casecompare;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyRowsCountInScheduledCaseComparisonWidget implements Feature {

    private final int expectedCount;

    public VerifyRowsCountInScheduledCaseComparisonWidget(int expectedCount) {
        this.expectedCount = expectedCount;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyRowsCountInScheduledCaseComparisonWidget(expectedCount);
    }

}
