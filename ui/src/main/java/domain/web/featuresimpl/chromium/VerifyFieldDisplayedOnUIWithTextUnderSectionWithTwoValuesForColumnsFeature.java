package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature extends IntakeRecordBaseFeature implements Feature {

    private final String sectionName;
    private final String column1;
    private final String column1Value;
    private final String column2;
    private final String column2Value;
    private final String subsectionName;
    private final String fieldLabel;
    private final String fieldText;

    public VerifyFieldDisplayedOnUIWithTextUnderSectionWithTwoValuesForColumnsFeature(String sectionName, String column1, String column1Value, String column2, String column2Value, String subsectionName, String fieldLabel, String fieldText) {
        this.sectionName = sectionName;
        this.column1 = column1;
        this.column1Value = column1Value;
        this.column2 = column2;
        this.column2Value = column2Value;
        this.subsectionName = subsectionName;
        this.fieldLabel = fieldLabel;
        this.fieldText = fieldText;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseProcessingComponents().clickOnRecordButtonUnderSectionWithValuesInTwoColumns(sectionName, column1, column1Value, column2, column2Value);
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyFieldTextUnderSectionForExpandedSection(subsectionName, fieldLabel, fieldText);
        closeActiveSubtabForCP();
    }
}