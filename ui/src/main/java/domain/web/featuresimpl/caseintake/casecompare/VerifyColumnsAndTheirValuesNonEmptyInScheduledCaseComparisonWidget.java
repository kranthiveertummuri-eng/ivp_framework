package domain.web.featuresimpl.caseintake.casecompare;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget implements Feature {

    private final List<String> expectedColumns;

    public VerifyColumnsAndTheirValuesNonEmptyInScheduledCaseComparisonWidget(List<String> expectedColumns) {
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyColumnsInScheduledCaseComparisonWidget(expectedColumns)
                .verifyGridValuesAreNotEmptyInScheduledCaseComparisonWidget();
    }

}
