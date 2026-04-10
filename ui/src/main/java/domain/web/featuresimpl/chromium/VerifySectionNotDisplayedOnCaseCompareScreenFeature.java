package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifySectionNotDisplayedOnCaseCompareScreenFeature implements Feature {

    private final Section sectionName;

    public VerifySectionNotDisplayedOnCaseCompareScreenFeature(Section sectionName) {
        this.sectionName = sectionName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifySectionNotDisplayed(sectionName.getValue());
    }
}