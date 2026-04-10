package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;

public class NavigateToWorkListForInbox extends InboxRecordBaseFeature implements Feature {

    private final ItemsCategory itemsCategory;

    public NavigateToWorkListForInbox(ItemsCategory itemsCategory) {
        this.itemsCategory = itemsCategory;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openInboxListView(itemsCategory);
    }
}
