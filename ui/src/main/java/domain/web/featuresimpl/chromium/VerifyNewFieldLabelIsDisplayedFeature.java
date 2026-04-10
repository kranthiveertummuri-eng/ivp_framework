package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyNewFieldLabelIsDisplayedFeature implements Feature {

    private final String section;
    private final String field;

    public VerifyNewFieldLabelIsDisplayedFeature(String section, String field) {
        this.section = section;
        this.field = field;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyIfFieldLabelNewIsDisplayed(section, field);
    }
}