package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyTwoLinedFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final String sectionName;
    private final String subsectionName;
    private final String fieldLabel1;
    private final String fieldLabel2;
    private final String fieldText;
    private final int columnIndex;

    public VerifyTwoLinedFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(String sectionName, String subsectionName, String fieldLabel1, String fieldLabel2, int columnIndex, String fieldText) {
        this.sectionName = sectionName;
        this.subsectionName = subsectionName;
        this.fieldLabel1 = fieldLabel1;
        this.fieldLabel2 = fieldLabel2;
        this.columnIndex = columnIndex;
        this.fieldText = fieldText;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(sectionName, subsectionName, fieldLabel1, fieldLabel2, columnIndex, fieldText);
    }
}