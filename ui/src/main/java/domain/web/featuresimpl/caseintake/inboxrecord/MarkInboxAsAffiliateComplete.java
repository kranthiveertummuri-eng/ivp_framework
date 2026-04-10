package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static utils.WaitUtils.waitForSpinnerToDisappear;

public class MarkInboxAsAffiliateComplete extends InboxRecordBaseFeature implements Feature {
    private final IGlobalHeader globalHeader = CaseIntakePageFactory.getWrappedGlobalHeader();
    private final InboxComponentModel model;
    private final String popupMessage = "You are confirming all needed data is protected. You are closing this Inbox Item";
    private IInboxItemRecordPage page;

    public MarkInboxAsAffiliateComplete(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .openAffiliateComplete()
                .verifyMessage(popupMessage)
                .verifyCancelButtonDisplayed()
                .save();
        waitForSpinnerToDisappear();
        globalHeader.verifyTabClosed(model.getInboxItem());
    }
}