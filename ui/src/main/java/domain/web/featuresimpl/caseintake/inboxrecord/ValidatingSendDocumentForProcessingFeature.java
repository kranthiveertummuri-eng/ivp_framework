package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.TranslationOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TimeUtils;

import java.util.List;

import static data.picklists.DocumentExtractionStatusCIIB.EXCEPTION_CLASSIFICATION;
import static data.picklists.DocumentExtractionStatusCIIB.EXCEPTION_VALIDATION;
import static utils.JavaScriptFunction.waitForHTML;

public class ValidatingSendDocumentForProcessingFeature extends InboxRecordBaseFeature implements Feature {
    private final SDDto sdDto;
    private final SDDto translateSdDTO;
    private IInboxItemRecordPage page;
    private final List<String> columns;

    public ValidatingSendDocumentForProcessingFeature(SDDto sdDto, SDDto translateSdDTO, List<String> columns) {
        this.sdDto = sdDto;
        this.translateSdDTO = translateSdDTO;
        this.columns = columns;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing();
        UnifiedPageFactory.getSelectSourceDocumentOverlay().verifySelectSDTableColumns(columns);
        page.recordPageHeader().clickCloseButton();
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .selectFile(sdDto.getFileName())
                .selectFile(translateSdDTO.getFileName())
                .selectFileForTranslation(translateSdDTO.getFileName())
                .clickSendForProcessing();
        new TranslationOverlay().selectLanguage(translateSdDTO.getTranslateLanguage())
                .clickProceedBtn();
        waitForHTML();
        new GlobalHeader().refreshActiveTab();
        waitForHTML();

        TimeUtils.tryWaitUntil(() -> page.recordPageHeader().getDocumentProcessingStatus().equals(EXCEPTION_CLASSIFICATION), TimeUtils.TIMEOUT_XXL);
        if (EXCEPTION_CLASSIFICATION.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.getSourceGroupsComponent()
                    .openRecognizeForm()
                    .verifyRecognizeFormOpened()
                    .openRecognizeFormFrame()
                    .selectDocumentType("Unidentified Form")
                    .validate()
                    .ok()
                    .closeRecognizeForm()
                    .verifyClassifyFormDisappear();
        }

        TimeUtils.tryWaitUntil(() -> page.recordPageHeader().getDocumentProcessingStatus().equals(EXCEPTION_VALIDATION), TimeUtils.TIMEOUT_XXL);
        if (EXCEPTION_VALIDATION.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.getSourceGroupsComponent()
                    .openRecognizeForm()
                    .verifyRecognizeFormOpened()
                    .openRecognizeFormFrame()
                    .validate()
                    .ok()
                    .closeRecognizeForm()
                    .verifyRecognizeFormDisappear();
        }
        page.refreshUntilDocumentProcessingStatusIsCompleted();
    }
}