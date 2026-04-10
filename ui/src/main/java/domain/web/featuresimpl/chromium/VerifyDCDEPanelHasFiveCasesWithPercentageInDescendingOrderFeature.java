package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrderFeature implements Feature {

    public VerifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrderFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrder();
    }
}