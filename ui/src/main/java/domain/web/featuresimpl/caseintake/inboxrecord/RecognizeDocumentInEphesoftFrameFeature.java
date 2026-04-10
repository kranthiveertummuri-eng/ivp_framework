package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.testng.Assert;

import java.util.List;

import static data.picklists.DocumentExtractionStatusCIIB.*;
import static java.time.Duration.ofMinutes;

public class RecognizeDocumentInEphesoftFrameFeature extends InboxRecordBaseFeature implements Feature {

    public RecognizeDocumentInEphesoftFrameFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IInboxItemRecordPage page = UnifiedPageFactory.getWrappedInboxItemRecord();
        if (!IN_PROGRESS.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.getUpdateNotificator().refresh();
        }
        page.getUpdateNotificator().refresh();
        if (EXCEPTION_VALIDATION.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.recordPageHeader().verifyDocumentProcessingStatus(EXCEPTION_VALIDATION);
            page.getSourceGroupsComponent()
                    .openRecognizeForm()
                    .verifyRecognizeFormOpened()
                    .openRecognizeFormFrame()
                    .validate()
                    .ok()
                    .closeRecognizeForm()
                    .getUpdateNotificator(ofMinutes(15))
                    .refresh()
                    .verifyRecognizeFormDisappear();
        } else if (!isDocumentProcessingInProgress()) {
            Assert.fail("Unexpected document status");
        }
    }

    private boolean isDocumentProcessingInProgress() {
        return List.of(IN_PROGRESS, COMPLETE, EXCEPTION_VALIDATION)
                .contains(UnifiedPageFactory.getWrappedInboxItemRecord().recordPageHeader().getDocumentProcessingStatus());
    }
}