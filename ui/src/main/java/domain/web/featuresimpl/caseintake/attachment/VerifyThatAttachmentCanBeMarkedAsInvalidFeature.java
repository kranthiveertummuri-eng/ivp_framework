package domain.web.featuresimpl.caseintake.attachment;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

public class VerifyThatAttachmentCanBeMarkedAsInvalidFeature implements Feature {

    private String attachmentName;

    public VerifyThatAttachmentCanBeMarkedAsInvalidFeature(String attachmentName) {
        this.attachmentName = attachmentName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        JavaScriptFunction.waitForHTML();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(attachmentName)
                .clickMarkAsInvalid();
        CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                .selectInvalidReason("Not Required")
                .save();
        JavaScriptFunction.waitForHTML();
        UnifiedPageFactory.getAttachmentFullView()
                .verifyDocumentValidity(false)
                .verifyMarkAsValidButtonPresent(true);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}

