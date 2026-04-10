package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final String sectionName;
    private final String subsectionName;
    private final String fieldLabel;
    private final String fieldText;
    private final int columnIndex;

    public VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(String sectionName, String subsectionName, String fieldLabel, String fieldText, int columnIndex) {
        this.sectionName = sectionName;
        this.subsectionName = subsectionName;
        this.fieldLabel = fieldLabel;
        this.fieldText = fieldText;
        this.columnIndex = columnIndex;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyThatFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(sectionName, subsectionName, fieldLabel, columnIndex, fieldText);
    }
}