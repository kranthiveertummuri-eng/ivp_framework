package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyCaseOwnerFeature implements Feature {
    private final String ownerName;

    public VerifyCaseOwnerFeature( String ownerName) {
        this.ownerName = ownerName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyOwner(ownerName);
    }
}
