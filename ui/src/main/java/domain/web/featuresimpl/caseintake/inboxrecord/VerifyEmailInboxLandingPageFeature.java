package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEmailInboxLandingPageFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public VerifyEmailInboxLandingPageFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        page.recordPageHeader()
                .verifyIsChangeOwnerDisplayed(true)
                .verifyInboxSummaryDisplayed(true)
                .verifyDateReceivedFieldDisplayed(true)
                .verifyInboxStatusFieldDisplayed(true)
                .verifyIsMarkAsInvalidButtonDisplayed(true)
                .verifyIsQueryLettersButtonDisplayed(true)
                .verifyIsAssignToSelfButtonDisplayed(true);
        page.getSourceDocumentsComponent()
                .verifyRedactButtonExist(false)
                .verifyRedactButtonEnabled(false)
                .verifyIsUploadButtonExist(true)
                .verifyUploadButtonEnabled(true)
                .verifySendForProcessingEnabled(true);
        page.getBoxPreviewerComponent().verifyClickOnNewWindowBtn(false);
        page.getSourceDocumentsComponent()
                .openDocument(sdDto.getFileName())
                .verifyReprocessButton(false)
                .verifyMarkAsInvalidButton(true)
                .verifyRedactButton(true);
        page.getBoxPreviewerComponent().verifyBoxPreviewerComponentDisplayed(true);
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
