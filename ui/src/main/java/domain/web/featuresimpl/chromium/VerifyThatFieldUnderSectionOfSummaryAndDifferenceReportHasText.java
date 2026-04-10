package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText implements Feature {

    private final String sectionName;
    private final String field;
    private final String value;
    private final Integer index;

    public VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(String sectionName, String field, Integer index, String value) {
        this.sectionName = sectionName;
        this.field = field;
        this.index = index;
        this.value = value;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseProcessingComponents()
                .verifyThatFieldUnderSectionOfSummaryReportHasTextEqualTo(sectionName, field, index, value);
    }
}
