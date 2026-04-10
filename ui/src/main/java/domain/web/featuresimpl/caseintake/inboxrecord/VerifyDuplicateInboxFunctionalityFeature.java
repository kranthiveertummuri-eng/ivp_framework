package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class VerifyDuplicateInboxFunctionalityFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;

    public VerifyDuplicateInboxFunctionalityFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .verifyRedactButtonEnabled(false)
                .verifyUploadButtonEnabled(false)
                .verifyDocumentProcessingButtonEnabled(false);
        sdTableFeature.verifySelectForPreviewingCheckboxEnabled(true);
        sdTableFeature.verifyAddToAllGroupsToggleEnabled(true);
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(false);
        sdTableFeature.verifyReprocessButtonEnabled(false);
        page.getBoxPreviewerComponent()
                .verifyBoxPreviewerComponentDisplayed(true)
                .verifyOpenInNewWindowButtonEnabled(true);
    }
}
