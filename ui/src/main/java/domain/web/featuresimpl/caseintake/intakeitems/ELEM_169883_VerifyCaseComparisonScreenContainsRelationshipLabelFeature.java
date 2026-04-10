package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ELEM_169883_VerifyCaseComparisonScreenContainsRelationshipLabelFeature implements Feature {

    public ELEM_169883_VerifyCaseComparisonScreenContainsRelationshipLabelFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyThatRelationshipLabelIsPresent();
    }
}