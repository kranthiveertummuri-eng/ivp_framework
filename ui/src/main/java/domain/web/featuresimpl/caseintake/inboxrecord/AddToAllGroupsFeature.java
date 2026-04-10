package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.Messages;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class AddToAllGroupsFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDTableFeature emailSDTableFeature;
    private final SDDto SDDto;
    private IInboxItemRecordPage page;
    private Messages message;

    public AddToAllGroupsFeature(InboxComponentModel model, SDDto SDDto, Messages message) {
        this.model = model;
        this.emailSDTableFeature = new SDTableFeature(SDDto);
        this.SDDto = SDDto;
        this.message = message;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        emailSDTableFeature.switchAddToAllGroups();

        page.getSourceDocumentsComponent()
                .openAddToAllGroups()
                .verifyPopupDisplayed()
                .verifyMessage(String.format(message.getMessage(), SDDto.getFileName()))
                .yes();
    }
}

