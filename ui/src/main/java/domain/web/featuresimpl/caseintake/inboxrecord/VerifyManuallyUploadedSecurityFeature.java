package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.PIISecurityBooleanDto;
import data.dto.SDDto;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.apache.commons.lang.StringUtils;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyManuallyUploadedSecurityFeature extends InboxRecordBaseFeature implements Feature {

    private final SDDto sdDto;
    private IInboxItemRecordPage page;
    private PIISecurityBooleanDto pIISecurityBooleanDto;

    public VerifyManuallyUploadedSecurityFeature(SDDto sdDto, PIISecurityBooleanDto pIISecurityBooleanDto) {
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
                .openDocument(sdDto.getFileName());
        UnifiedPageFactory.getDocumentViewerPage()
                .verifyContainsPIICheckbox(false)
                .verifyPreviewAccessRestricted(false)
                .verifyAddToAllCheckbox(false)
                .verifyDownloadButton(true)
                .verifyPrintButton(true)
                .verifyEditButton(true)
                .clickOnEditButton()
                .verifyContainsPIICheckboxOnEdit(pIISecurityBooleanDto.getContainsPIIEnabled(), false)
                .verifyAddToAllCheckboxOnEdit(true, false)
                .clickOnAddToAllButton();
        if(pIISecurityBooleanDto.getContainsPIIEnabled()){
            UnifiedPageFactory.getDocumentViewerPage()
                    .clickOnContainsButton();
        }
        UnifiedPageFactory.getDocumentViewerPage()
                .clickOnSaveButton()
                .verifyAddToAllCheckbox(true)
                .verifyContainsPIICheckbox(pIISecurityBooleanDto.getContainsPIIAfterEdit());
        UnifiedPageFactory.getDocumentViewerPage()
                .clickRedact()
                .verifyRedactionFormOpened()
                .switchToFrame()
                .redactCanvas()
                .clickRedactButton()
                .verifyRedactionCanvas()
                .yes()
                .switchOutOfFrame();
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
        UnifiedPageFactory.getWrappedGlobalHeader().refreshActiveTab();
        page.getSourceDocumentsComponent().verifyDocumentStatus(getRedactedModel().getFileName(), DocumentExtractionStatusCIIB.NOT_STARTED.getName());
        page.getSourceDocumentsComponent()
                .openDocument(StringUtils.substringBeforeLast(sdDto.getFileName(), ".") + "_redacted.pdf");
        UnifiedPageFactory.getDocumentViewerPage()
                .verifyContainsPIICheckbox(false)
                .verifyAddToAllCheckbox(false)
                .verifyIsRedactedCheckbox(true)
                .clickOnEditButton()
                .verifyContainsPIICheckboxOnEdit(pIISecurityBooleanDto.getContainsPIIEnabled(),false)
                .verifyAddToAllCheckboxOnEdit(pIISecurityBooleanDto.getAddToAllEnabled(), false);
    }

    private SDDto getRedactedModel() {
        return SDDto.builder()
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .fileName("_redacted.pdf")
                .build()
                .editOf(sdDto);
    }
}
