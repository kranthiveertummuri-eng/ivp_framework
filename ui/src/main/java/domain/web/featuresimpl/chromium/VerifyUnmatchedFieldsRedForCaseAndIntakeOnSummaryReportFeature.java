package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.io.File;

public class VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature implements Feature {

    private final File differenceReport;
    private final String field;
    private final Character fieldSelected;
    private final int index;

    public VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(File differenceReport, String field, char fieldSelected, int index) {
        this.differenceReport = differenceReport;
        this.field = field;
        this.fieldSelected = fieldSelected;
        this.index = index;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getPDFReportParsing()
                .verifySummaryReportFieldIsRedColoredAtIndex(differenceReport, field, fieldSelected, index);
    }
}