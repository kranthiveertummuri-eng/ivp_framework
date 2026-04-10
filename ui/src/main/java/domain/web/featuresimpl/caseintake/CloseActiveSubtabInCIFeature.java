package domain.web.featuresimpl.caseintake;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class CloseActiveSubtabInCIFeature implements Feature {

    public CloseActiveSubtabInCIFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}