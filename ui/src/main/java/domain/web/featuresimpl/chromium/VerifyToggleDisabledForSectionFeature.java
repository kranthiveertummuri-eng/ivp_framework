package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseprocessing.CaseProcessingComponents;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyToggleDisabledForSectionFeature implements Feature {

    private final String sectionName;

    public VerifyToggleDisabledForSectionFeature(String sectionName) {
        this.sectionName = sectionName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getCaseMerge()
                .verifySectionToggleIsDisabled(sectionName);
    }
}