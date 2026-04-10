package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static data.picklists.DocumentExtractionStatusCIIB.IN_PROGRESS;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class SendDocumentForProcessingFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public SendDocumentForProcessingFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .selectFile(sdDto.getFileName())
                .clickSendForProcessing();
        waitForSpinnerToDisappear();
        if (!IN_PROGRESS.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.getUpdateNotificator().refresh();
        }
    }
}
