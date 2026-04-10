package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.io.File;

public class VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature implements Feature {

    private final File differenceReport;
    private final String fieldName;
    private final int index;

    public VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(File differenceReport, String fieldName, int index) {
        this.differenceReport = differenceReport;
        this.fieldName = fieldName;
        this.index = index;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getPDFReportParsing()
                .verifySummaryReportFieldIsGreyColoredAtIndex(differenceReport, fieldName, index);
    }
}