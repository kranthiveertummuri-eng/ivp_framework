package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyNotVisitedAllTheSectionsWarningAndClickOkFeature implements Feature {

    public VerifyNotVisitedAllTheSectionsWarningAndClickOkFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseMerge()
                .verifyNotVisitedAllTheSectionsWarning()
                .clickOkButtonInSectionToggleWarningMessage();
    }
}