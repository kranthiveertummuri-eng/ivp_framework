package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyDCDEPanelDisplayedWithAllColumnsFeature implements Feature {

    public VerifyDCDEPanelDisplayedWithAllColumnsFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyDCDEPanelDisplayedWithAllColumns();
    }
}