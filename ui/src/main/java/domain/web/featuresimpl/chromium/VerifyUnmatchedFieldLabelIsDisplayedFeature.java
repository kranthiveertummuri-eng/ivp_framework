package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyUnmatchedFieldLabelIsDisplayedFeature implements Feature {

    private final String section;
    private final String field;

    public VerifyUnmatchedFieldLabelIsDisplayedFeature(String section, String field) {
        this.section = section;
        this.field = field;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyIfFieldLabelUnmatchedIsDisplayed(section, field);
    }
}