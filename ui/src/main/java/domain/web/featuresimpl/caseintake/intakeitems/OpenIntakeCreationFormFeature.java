package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

public class OpenIntakeCreationFormFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.pageHeader().clickNewIntake();
    }
}
