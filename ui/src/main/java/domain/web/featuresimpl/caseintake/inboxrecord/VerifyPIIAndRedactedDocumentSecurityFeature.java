package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.PIISecurityBooleanDto;
import data.dto.SDDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPIIAndRedactedDocumentSecurityFeature extends InboxRecordBaseFeature implements Feature {

    private final SDDto sdDto;
    private IInboxItemRecordPage page;
   private PIISecurityBooleanDto pIISecurityBooleanDto;

    public VerifyPIIAndRedactedDocumentSecurityFeature(SDDto sdDto, PIISecurityBooleanDto pIISecurityBooleanDto) {
        this.sdDto = sdDto;
        this.pIISecurityBooleanDto = pIISecurityBooleanDto;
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
                .verifyContainsPIICheckbox(pIISecurityBooleanDto.getContainsPII())
                .verifyPreviewAccessRestricted(false)
                .verifyAddToAllCheckbox(false)
                .verifyDownloadButton(true)
                .verifyPrintButton(true)
                .verifyEditButton(true)
                .verifyIsRedactedCheckbox(false)
                .clickOnEditButton()
                .verifyContainsPIICheckboxOnEdit(pIISecurityBooleanDto.getContainsPIIEnabled(), pIISecurityBooleanDto.getContainsPII())
                .verifyAddToAllCheckboxOnEdit(pIISecurityBooleanDto.getAddToAllEnabled(), false);
        if(pIISecurityBooleanDto.getContainsPIIEnabled()){
            UnifiedPageFactory.getDocumentViewerPage()
                    .clickOnContainsButton();
        }
        if(pIISecurityBooleanDto.getAddToAllEnabled()){
            UnifiedPageFactory.getDocumentViewerPage()
                    .clickOnAddToAllButton();
        }
        UnifiedPageFactory.getDocumentViewerPage()
                .clickOnSaveButton()
                .verifyContainsPIICheckbox(pIISecurityBooleanDto.getContainsPIIAfterEdit())
                .verifyAddToAllCheckbox(pIISecurityBooleanDto.getAddToAll());
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}