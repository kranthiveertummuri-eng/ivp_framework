package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.time.Duration;
import java.util.List;

import static data.picklists.DocumentExtractionStatusCIIB.*;

public class WaitForDesiredTimeToGetInboxProcessedFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;
    private final Duration duration;

    public WaitForDesiredTimeToGetInboxProcessedFeature(InboxComponentModel model, SDDto sdDto, Duration duration) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.duration = duration;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        int maxRetryNumber = 3;
        for (int i = 0; i < maxRetryNumber && isDocumentProcessingInProgress(); i++) {
            page.getUpdateNotificator(duration)
                    .refresh();
        }
    }


    private boolean isDocumentProcessingInProgress() {
        return List.of(REQUESTED, IN_PROGRESS, EXCEPTION_CLASSIFICATION, EXCEPTION_VALIDATION)
                .contains(page.recordPageHeader().getDocumentProcessingStatus());
    }
}
