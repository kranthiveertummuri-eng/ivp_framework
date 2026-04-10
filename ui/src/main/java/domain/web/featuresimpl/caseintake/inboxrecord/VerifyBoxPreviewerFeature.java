package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IBoxPreviewerComponent;

import java.util.Objects;

public class VerifyBoxPreviewerFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private boolean download;
    private final String docName;


    public VerifyBoxPreviewerFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.docName = sdDto.getFileName();
        this.download = true;
    }

    public VerifyBoxPreviewerFeature(String docName, boolean download) {
        this.docName = docName;
        this.download = download;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        IDocumentViewerPage iDocumentViewerPage = UnifiedPageFactory.getWrappedInboxItemRecord()
                .getSourceDocumentsComponent()
                .openDocument(docName);
        IBoxPreviewerComponent iBoxPreviewerComponent = iDocumentViewerPage.verifyDocumentValidity(true)
                .getDocumentPreviewerComponent()
                .verifyBoxPreviewerComponentDisplayed(true);
        if (download) {
            iBoxPreviewerComponent.downloadPDF();
        }
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
