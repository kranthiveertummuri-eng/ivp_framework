package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfAttachmentPresentOnCasePageFeature implements Feature {

    private String cellText;
    private boolean shouldBeEnabled;

    public VerifyIfAttachmentPresentOnCasePageFeature(String cellText, boolean shouldBeEnabled) {
        this.cellText = cellText;
        this.shouldBeEnabled = shouldBeEnabled;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .waitUntilLoaded()
                .verifyAttachmentsGridContainsItem(cellText, shouldBeEnabled);
    }
}

