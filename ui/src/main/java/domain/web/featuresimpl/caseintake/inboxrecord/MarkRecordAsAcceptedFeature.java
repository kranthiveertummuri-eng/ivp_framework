package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.ItemStatus.ACCEPTED;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class MarkRecordAsAcceptedFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public MarkRecordAsAcceptedFeature(InboxComponentModel model) {
        this.model = model;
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
                .acceptAll();
        waitForHTML();
        waitForSpinnerToDisappear(250000);
        page.recordPageHeader()
                .waitForStatusChanged(ACCEPTED.getLabel());
    }
}