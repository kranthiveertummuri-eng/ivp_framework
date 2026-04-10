package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfSourceDocumentGridIsPresentFeature implements Feature {

    private final boolean shouldBePresent;

    public VerifyIfSourceDocumentGridIsPresentFeature(boolean shouldBePresent) {
        this.shouldBePresent = shouldBePresent;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyIfSourceDocumentsGridExists(shouldBePresent);
    }
}

