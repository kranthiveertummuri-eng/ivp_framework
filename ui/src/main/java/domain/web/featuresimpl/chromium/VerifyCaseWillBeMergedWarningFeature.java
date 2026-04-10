package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyCaseWillBeMergedWarningFeature implements Feature {

    public VerifyCaseWillBeMergedWarningFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseMerge()
                .verifyCaseWillBeMergedWarning();
    }
}