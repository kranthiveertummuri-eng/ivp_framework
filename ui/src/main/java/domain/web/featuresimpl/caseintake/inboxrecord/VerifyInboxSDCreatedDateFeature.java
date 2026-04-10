package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.time.LocalDateTime;

public class VerifyInboxSDCreatedDateFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private SDDto sdDto;
    private LocalDateTime expectedCreatedDate;
    private SDTableFeature sdTableFeature;
    private ItemsCategory itemsCategory;

    public VerifyInboxSDCreatedDateFeature(InboxComponentModel inboxItemModel, SDDto sdDto, LocalDateTime expectedCreatedDate) {
        this(inboxItemModel, sdDto, expectedCreatedDate, ItemsCategory.GENERAL);
    }

    public VerifyInboxSDCreatedDateFeature(InboxComponentModel inboxItemModel, SDDto sdDto, LocalDateTime expectedCreatedDate, ItemsCategory category) {
        this.inboxItemModel = inboxItemModel;
        this.sdDto = sdDto;
        this.expectedCreatedDate = expectedCreatedDate;
        this.itemsCategory = category;
    }


    @Override
    public void init() {
        openInboxItemRecordPage(itemsCategory, inboxItemModel);
        sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void execute() {
        sdTableFeature.waitUntilSourceDocumentsLoaded();
        sdTableFeature.checkSDCreatedDate(expectedCreatedDate);
    }
}
