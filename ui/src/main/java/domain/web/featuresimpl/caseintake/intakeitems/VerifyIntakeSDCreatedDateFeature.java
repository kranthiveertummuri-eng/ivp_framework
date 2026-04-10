package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.time.LocalDateTime;

public class VerifyIntakeSDCreatedDateFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private SDDto sdDto;
    private LocalDateTime expectedCreatedDate;
    private SDTableFeature sdTableFeature;
    private ItemsCategory itemsCategory;

    public VerifyIntakeSDCreatedDateFeature(InboxComponentModel inboxItemModel, SDDto sdDto, LocalDateTime expectedCreatedDate) {
        this(inboxItemModel, sdDto, expectedCreatedDate, ItemsCategory.GENERAL);
    }

    public VerifyIntakeSDCreatedDateFeature(InboxComponentModel inboxItemModel, SDDto sdDto, LocalDateTime expectedCreatedDate, ItemsCategory category) {
        this.inboxItemModel = inboxItemModel;
        this.sdDto = sdDto;
        this.expectedCreatedDate = expectedCreatedDate;
        this.itemsCategory = category;
    }


    @Override
    public void init() {
        openIntakeItemRecordPage(itemsCategory, inboxItemModel);
        sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void execute() {
        sdTableFeature.waitUntilSourceDocumentsLoaded();
        sdTableFeature.checkSDCreatedDate(expectedCreatedDate);
    }
}
