package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyToggleEnabledForSectionFeature implements Feature {

    private final String sectionName;

    public VerifyToggleEnabledForSectionFeature(String sectionName) {
        this.sectionName = sectionName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseMerge()
                .verifySectionToggleIsEnabled(sectionName);
    }
}