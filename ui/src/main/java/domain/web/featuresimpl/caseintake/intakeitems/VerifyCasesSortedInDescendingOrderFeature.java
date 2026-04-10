package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyCasesSortedInDescendingOrderFeature implements Feature {

    public VerifyCasesSortedInDescendingOrderFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getDuplicateSearchOverlay()
                .verifyPercentageResultInDescendingOrder();
    }
}