package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnToggleButtonForSection implements Feature {

    private final String sectionLabel;

    public ClickOnToggleButtonForSection(String sectionLabel) {
        this.sectionLabel = sectionLabel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnToggleButtons(sectionLabel);
        CaseIntakePageFactory.getCaseMerge().clickOkButtonInSectionToggleWarningMessage();
    }
}