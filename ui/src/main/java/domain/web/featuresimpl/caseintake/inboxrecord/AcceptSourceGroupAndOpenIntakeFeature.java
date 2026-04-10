package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import static data.enums.caseintake.ItemStatus.NEW;
import static data.enums.caseintake.SourceGroup.GROUP1;

public class AcceptSourceGroupAndOpenIntakeFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;

    public AcceptSourceGroupAndOpenIntakeFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .addNewGroup()
                .expandSourceGroup(GROUP1)
                .addFile(GROUP1)
                .selectFirstDocumentFromDropdown(GROUP1)
                .accept(GROUP1);

        page.getSourceGroupsComponent()
                .verifyGroupColorGreen(GROUP1)
                .openIntakeItem()
                .recordPageHeader()
                .verifyIntakeStatus(NEW);
    }
}