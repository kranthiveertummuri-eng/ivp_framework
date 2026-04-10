package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SourceGroup.*;

public class AvailabilitySourceGroupButtonsFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public AvailabilitySourceGroupButtonsFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        String fileNameColumn = "File Name";
        String invalidReasonColumn = "Invalid Reason";
        page.getSourceGroupsComponent()
                .expandSourceGroup(UNGROUPED_DOCUMENTS)
                .expandSourceGroup(GROUP1)
                .expandSourceGroup(INVALID_DOCUMENTS)
                .verifyAcceptBtnEnabled(GROUP1, true)
                .verifyDeleteGroupBtnEnabled(GROUP1, true)
                .verifySourceGroupColumnDisplayed(GROUP1, fileNameColumn, true);

        page.getSourceGroupsComponent()
                .verifySourceGroupColumnDisplayed(UNGROUPED_DOCUMENTS, fileNameColumn, true)
                .verifyMarkAsInvalidIconsEnabled(true);

        page.getSourceGroupsComponent()
                .verifySourceGroupColumnDisplayed(INVALID_DOCUMENTS, fileNameColumn, true)
                .verifySourceGroupColumnDisplayed(INVALID_DOCUMENTS, invalidReasonColumn, true);
    }
}

