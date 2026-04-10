package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyGridEditButtonDisabledForSectionWithValuesInTwoColumnsFeature extends IntakeRecordBaseFeature implements Feature {
    private final String section;
    private final String column1;
    private final String column1Value;
    private final String column2;
    private final String column2Value;

    public VerifyGridEditButtonDisabledForSectionWithValuesInTwoColumnsFeature(String section, String column1,String column1Value, String column2,  String column2Value) {
        this.section = section;
        this.column1 = column1;
        this.column1Value = column1Value;
        this.column2 = column2;
        this.column2Value = column2Value;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IProductFullView iProductFullView = UnifiedPageFactory.getProductFullView();
        iProductFullView.verifyGridEditButtonDisabledForSectionWithValuesInTwoColumns(section, column1, column1Value, column2, column2Value);
    }
}