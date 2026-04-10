package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyGridValueForSectionAndColumnFeature extends IntakeRecordBaseFeature implements Feature {
    private final String section;
    private final String row;
    private final String column;
    private final String expectedValue;

    public VerifyGridValueForSectionAndColumnFeature(String section, String row, String column, String expectedValue) {
        this.section = section;
        this.row = row;
        this.column = column;
        this.expectedValue = expectedValue;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IProductFullView iProductFullView = UnifiedPageFactory.getProductFullView();
        iProductFullView.verifyGridValueForSectionAndColumn(section, row, column, expectedValue);
    }
}