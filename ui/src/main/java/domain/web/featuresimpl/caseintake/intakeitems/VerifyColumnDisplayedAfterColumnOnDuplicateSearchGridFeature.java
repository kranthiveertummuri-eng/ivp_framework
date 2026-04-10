package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature implements Feature {

    private final String firstColumn;
    private final String secondColumn;

    public VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature(String firstColumn, String secondColumn) {
        this.firstColumn = firstColumn;
        this.secondColumn = secondColumn;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        waitForSpinnerToDisappear();
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyColumnDisplayedAfterColumnOnDuplicateSearchGrid(firstColumn, secondColumn);
    }
}