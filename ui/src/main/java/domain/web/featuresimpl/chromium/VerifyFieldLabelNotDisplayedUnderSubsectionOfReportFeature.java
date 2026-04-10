package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature implements Feature {

    private final String subsectionName;
    private final String fieldLabel;
    private final int columnIndex;

    public VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(String subsectionName, String fieldLabel, int columnIndex) {
        this.subsectionName = subsectionName;
        this.fieldLabel = fieldLabel;
        this.columnIndex = columnIndex;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyThatFieldLabelNotDisplayedUnderSubSectionOfSummaryReport(subsectionName, fieldLabel, columnIndex);
    }
}