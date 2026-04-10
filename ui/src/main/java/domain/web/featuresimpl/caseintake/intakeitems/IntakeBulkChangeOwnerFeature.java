package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import utils.TimeUtils;

import java.util.List;

public class IntakeBulkChangeOwnerFeature extends IntakeRecordBaseFeature implements Feature {

    private List<InboxComponentModel> itemsToSelect;
    private String owner;
    private String toastMessage;

    public IntakeBulkChangeOwnerFeature(List<InboxComponentModel> itemsToSelect, String owner, String toastMessage) {
        this.itemsToSelect = itemsToSelect;
        this.toastMessage = toastMessage;
        this.owner = owner;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems().pageHeader().refresh();
        TimeUtils.waitABit();
        itemsToSelect.forEach(el -> new TableFeature(el).selectIntakeRow());
        inboxItemsPage.clickOnChangeOwnerButton()
                .selectOwner(owner)
                .clickSave();
        inboxItemsPage.verifyToasterMessage(toastMessage);
    }
}
