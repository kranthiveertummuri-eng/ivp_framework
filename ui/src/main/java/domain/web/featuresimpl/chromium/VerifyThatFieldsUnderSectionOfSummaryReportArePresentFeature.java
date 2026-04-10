package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

public class VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature implements Feature {

    private final String sectionName;
    private final List<String> fieldsNames;

    public VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature(String sectionName, List<String> fieldsNames) {
        this.sectionName = sectionName;
        this.fieldsNames = fieldsNames;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
        .verifyThatFieldsUnderSectionOfSummaryReportArePresent(sectionName, fieldsNames.toArray(new String[0]));

    }
}
