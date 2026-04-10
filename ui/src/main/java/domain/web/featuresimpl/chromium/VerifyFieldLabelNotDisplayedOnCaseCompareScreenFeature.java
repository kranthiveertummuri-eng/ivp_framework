package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature implements Feature {

    private final Section section;
    private final String recordName;
    private final String subSection;
    private final String field;

    public VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section section, String recordName, String subSection, String field) {
        this.section = section;
        this.recordName = recordName;
        this.subSection = subSection;
        this.field = field;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyFieldLabelNotDisplayed(section, recordName, subSection, field);
    }
}