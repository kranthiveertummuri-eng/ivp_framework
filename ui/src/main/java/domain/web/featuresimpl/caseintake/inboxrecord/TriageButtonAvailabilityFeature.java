package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public class TriageButtonAvailabilityFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private boolean isEnable;
    private SDDto sdDto;


    public TriageButtonAvailabilityFeature(InboxComponentModel model, SDDto sdDto, boolean isEnable) {
        this(model, sdDto, isEnable, true);
    }

    public TriageButtonAvailabilityFeature(InboxComponentModel model, SDDto sdDto, boolean isEnable, boolean isPresent) {
        this.model = model;
        this.isEnable = isEnable;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.TRIAGE, model);
    }

    @Override
    public void execute() {
        IDocumentViewerPage iDocumentViewerPage = page.getSourceDocumentsComponent().openDocument(sdDto.getFileName());
        iDocumentViewerPage.verifyDocumentValidity(true);
            iDocumentViewerPage.clickTriageAccept()
                    .verifyActionIsRestricted(isEnable)
                    .closeDialog()
                    .clickTriageReject()
                    .verifyActionIsRestricted(isEnable)
                    .closeDialog();
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
