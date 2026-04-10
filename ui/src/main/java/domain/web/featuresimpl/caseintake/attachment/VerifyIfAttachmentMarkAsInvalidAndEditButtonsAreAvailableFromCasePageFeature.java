package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature implements Feature {

    private String attachmentName;
    private boolean shouldBeAvailable;

    public VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(String attachmentName, boolean shouldBeAvailable) {
        this.attachmentName = attachmentName;
        this.shouldBeAvailable = shouldBeAvailable;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(attachmentName)
                .verifyAttachmentMarkAsInvalidAndEditButtonsAreAvailable(shouldBeAvailable);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

    }
}

