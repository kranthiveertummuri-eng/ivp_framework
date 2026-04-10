package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyNonPIIUserOriginalDocumentFeature extends InboxRecordBaseFeature implements Feature {
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public VerifyNonPIIUserOriginalDocumentFeature(SDDto sdDto) {
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getSourceDocumentsComponent()
                .openDocument(sdDto.getFileName())
                .clickRedact();
        UnifiedPageFactory.getDocumentViewerPage()
                .verifyActionRestrictedMessage()
                .clickOnCloseButton();
        UnifiedPageFactory.getDocumentViewerPage()
                .clickMarkAsInvalid()
                .verifyActionRestrictedMessage()
                .clickOnCloseButton();
        UnifiedPageFactory.getDocumentViewerPage()
                          .verifyContainsPIICheckbox(true)
                          .verifyPreviewAccessRestricted(true)
                          .verifyIsRedactedCheckbox(false)
                          .verifyDownloadButton(false)
                          .verifyPrintButton(false)
                          .verifyEditButton(true)
                          .clickOnEditButton()
                          .verifyContainsPIICheckboxOnEdit(false,true)
                          .clickOnAddToAllButton()
                          .clickOnSaveButton()
                          .verifyAddToAllCheckbox(true);
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
