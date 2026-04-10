package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.io.File;

public class VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature implements Feature {

    private final File differenceReport;
    private final String field;
    private final int index;

    public VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(File differenceReport, String field, int index) {
        this.differenceReport = differenceReport;
        this.field = field;
        this.index = index;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getPDFReportParsing()
                .verifyDifferenceReportFieldIsRedColoredAtIndex(differenceReport, field, index);
    }
}