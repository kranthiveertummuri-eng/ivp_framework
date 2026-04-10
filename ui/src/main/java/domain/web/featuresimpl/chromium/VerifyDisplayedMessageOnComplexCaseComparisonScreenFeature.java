package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyDisplayedMessageOnComplexCaseComparisonScreenFeature implements Feature {

    private final String message;

    public VerifyDisplayedMessageOnComplexCaseComparisonScreenFeature(String message) {
        this.message = message;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyDisplayedMessageOnComplexCaseComparisonScreenFeature(message);
    }
}