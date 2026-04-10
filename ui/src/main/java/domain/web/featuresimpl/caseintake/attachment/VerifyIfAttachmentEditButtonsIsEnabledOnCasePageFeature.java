package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature implements Feature {

    private String cellText;
    private boolean shouldBeEnabled;

    public VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(String cellText, boolean shouldBeEnabled) {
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
                .verifyAttachmentEditButtonIsEnabled(cellText, shouldBeEnabled);
    }
}

