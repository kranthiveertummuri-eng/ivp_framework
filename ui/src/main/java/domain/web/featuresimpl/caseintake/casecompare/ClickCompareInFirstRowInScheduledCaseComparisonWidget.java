package domain.web.featuresimpl.caseintake.casecompare;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickCompareInFirstRowInScheduledCaseComparisonWidget implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickCompareOnFirstItemInScheduledCaseComparisonWidget();
    }

}
