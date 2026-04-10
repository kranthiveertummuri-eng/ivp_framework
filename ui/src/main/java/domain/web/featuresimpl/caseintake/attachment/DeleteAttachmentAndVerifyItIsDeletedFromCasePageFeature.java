package domain.web.featuresimpl.caseintake.attachment;

import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class DeleteAttachmentAndVerifyItIsDeletedFromCasePageFeature implements Feature {

    private String attachmentName;

    public DeleteAttachmentAndVerifyItIsDeletedFromCasePageFeature(String attachmentName) {
        this.attachmentName = attachmentName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickAttachmentDeleteButton(attachmentName)
                .selectJustification(Justification.NOT_REQUIRED.getValue())
                .clickSave()
                .waitUntilLoaded()
                .verifyAttachmentsGridContainsItem(attachmentName, false);
    }
}

