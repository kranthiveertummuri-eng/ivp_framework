package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class RedactFileInboxFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public RedactFileInboxFeature(InboxComponentModel model, SDDto sdDto) {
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
        page.getSourceDocumentsComponent()
                .openDocument(sdDto.getFileName())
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
    }

    private SDDto getRedactedModel() {
        return SDDto.builder()
                .documentStatus(DocumentExtractionStatusCIIB.NOT_STARTED.getName())
                .fileName("_redacted.pdf")
                .build()
                .editOf(sdDto);
    }
}
