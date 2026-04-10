package domain.web.featuresimpl.caseintake.casecompare;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyStatusOfFirstItemInScheduledCaseComparisonWidget implements Feature {

private final String expectedStatus;
    public VerifyStatusOfFirstItemInScheduledCaseComparisonWidget(String expectedStatus) {
        this.expectedStatus = expectedStatus;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyStatusOfFirstItemInScheduledCaseComparisonWidget(expectedStatus);
    }

}
