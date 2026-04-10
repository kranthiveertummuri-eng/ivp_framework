package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class ClickOnCreateFollowUpFeature implements Feature {

    public ClickOnCreateFollowUpFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseMerge()
                .clickOnCreateFollowUp();
    }
}