package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.io.File;
import java.util.List;

public class VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature implements Feature {

    private final File differenceReport;
    private final List<String> fields;
    private final int index;

    public VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(File differenceReport, List<String> fields, int index) {
        this.differenceReport = differenceReport;
        this.fields = fields;
        this.index = index;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getPDFReportParsing()
                .verifyDifferenceReportFieldIsRedColoredAtIndex(differenceReport, fields, index);
    }
}