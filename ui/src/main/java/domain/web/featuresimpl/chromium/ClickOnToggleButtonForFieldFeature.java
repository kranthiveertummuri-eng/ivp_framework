package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnToggleButtonForFieldFeature implements Feature {

    private final String fieldLabel;

    public ClickOnToggleButtonForFieldFeature(String fieldLabel) {
        this.fieldLabel = fieldLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnToggleButtons(fieldLabel);
    }
}